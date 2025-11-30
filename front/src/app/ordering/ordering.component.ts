import {Component, OnInit} from '@angular/core';
import {NgIf} from "@angular/common";
import {ReactiveFormsModule} from "@angular/forms";
import {AuthService} from "../auth/auth.service";
import {Router} from "@angular/router";
import {GlobalService} from "../global.service";
import {OrderingService} from "./ordering.service";
import {NavigateDirective} from "../navigate.directive";

@Component({
	selector: 'app-ordering',
	standalone: true,
	imports: [
		NgIf,
		ReactiveFormsModule,
		NavigateDirective
	],
	templateUrl: './ordering.component.html',
})

export class OrderingComponent implements OnInit {

	orderings: any[] = [];

	constructor(
		private authService: AuthService,
		private router: Router,
		private global: GlobalService,
		private orderingService: OrderingService,
	) {
	}

	get role() {
		return this.global.role;
	}

	ngOnInit(): void {
		this.authService.getUser().add(() => {
			if (this.role !== 'MANAGER' && this.role !== 'USER') this.router.navigate(['/login'])
		})

		this.orderingService.orderingSubject.subscribe(value => {
			this.orderings = value.orderings;
		})
		this.orderingService.findAll();
	}

	reject(id: number) {
		this.orderingService.reject(id);
	}

	confirmed(id: number) {
		this.orderingService.confirmed(id);
	}

	delivered(id: number) {
		this.orderingService.delivered(id);
	}

	done(id: number) {
		this.orderingService.done(id);
	}
}
