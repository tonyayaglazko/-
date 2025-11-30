import {Component, OnInit} from '@angular/core';
import {StatsService} from "../stats.service";
import {AlertService} from "../../alert/alert.service";
import {NgApexchartsModule} from "ng-apexcharts";

@Component({
	selector: 'app-stats-orderings-done-reject',
	standalone: true,
	imports: [
		NgApexchartsModule
	],
	templateUrl: './stats-orderings-done-reject.component.html',
})

export class StatsOrderingsDoneRejectComponent implements OnInit {

	public chartOptions: any;

	names: any[] = [];
	values: any[] = [];

	constructor(
		private statsService: StatsService,
		private alert: AlertService,
	) {
	}

	ngOnInit(): void {
		this.statsService.orderingsDoneReject().subscribe({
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
			chart: {
				height: 500,
				type: "pie"
			},
			labels: this.names,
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
