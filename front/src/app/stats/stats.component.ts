import {Component, OnInit} from '@angular/core';
import {AuthService} from "../auth/auth.service";
import {Router} from "@angular/router";
import {NgClass, NgIf} from "@angular/common";
import {NgApexchartsModule} from "ng-apexcharts";
import {FormsModule} from "@angular/forms";
import {GlobalService} from "../global.service";
import {UserCardComponent} from "../user/user-card/user-card.component";
import {ToyService} from "../toy/toy.service";
import {StatsOrderingStatusesComponent} from "./stats-ordering-statuses/stats-ordering-statuses.component";
import {StatsOrderingsDoneRejectComponent} from "./stats-orderings-done-reject/stats-orderings-done-reject.component";

@Component({
	selector: 'app-stats',
	standalone: true,
	imports: [
		NgApexchartsModule,
		NgIf,
		NgClass,
		FormsModule,
		UserCardComponent,
		StatsOrderingStatusesComponent,
		StatsOrderingsDoneRejectComponent
	],
	templateUrl: './stats.component.html',
})

export class StatsComponent implements OnInit {

	toys: any[] = [];

	constructor(
		private authService: AuthService,
		private router: Router,
		private global: GlobalService,
		private toyService: ToyService,
	) {
	}

	ngOnInit(): void {
		this.authService.getUser().add(() => {
			if (this.global.role !== 'ADMIN') this.router.navigate(['/login']);
		})

		this.toyService.toySubject.subscribe(value => {
			this.toys = value.toys;
		})
		this.toyService.findAll();
	}

}
