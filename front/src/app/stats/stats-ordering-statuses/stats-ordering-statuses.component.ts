import {Component, OnInit} from '@angular/core';
import {StatsService} from "../stats.service";
import {AlertService} from "../../alert/alert.service";
import {NgApexchartsModule} from "ng-apexcharts";

@Component({
	selector: 'app-stats-ordering-statuses',
	standalone: true,
	imports: [
		NgApexchartsModule
	],
	templateUrl: './stats-ordering-statuses.component.html',
})

export class StatsOrderingStatusesComponent implements OnInit {

	public chartOptions: any;

	names: any[] = [];
	values: any[] = [];

	constructor(
		private statsService: StatsService,
		private alert: AlertService,
	) {
	}

	ngOnInit(): void {
		this.statsService.orderingStatuses().subscribe({
			next: (res: any) => {
				this.names = res.data.names;
				this.values = res.data.values;
				this.draw();
			},
			error: (e: any) => {
				console.log(e.error);
				this.alert.showAlertMessage(e.error.message);
			}
		})
	}

	draw() {
		this.chartOptions = {
			series: this.values,
			labels: this.names,
			chart: {
				height: 500,
				type: "polarArea"
			},
			stroke: {
				colors: ["#fff"]
			},
			fill: {
				opacity: 0.8
			},
			responsive: [
				{
					breakpoint: 480,
					options: {
						chart: {
							width: 200
						},
						legend: {
							position: "bottom"
						}
					}
				}
			]
		};
	}

}
