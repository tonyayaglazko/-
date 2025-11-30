import {Component, OnInit} from '@angular/core';
import {NgIf} from "@angular/common";
import {ReactiveFormsModule} from "@angular/forms";
import {AuthService} from "../auth/auth.service";
import {GlobalService} from "../global.service";
import {ToyService} from "./toy.service";
import {NavigateDirective} from "../navigate.directive";

@Component({
	selector: 'app-toy',
	standalone: true,
	imports: [
		NgIf,
		ReactiveFormsModule,
		NavigateDirective
	],
	templateUrl: './toy.component.html',
})

export class ToyComponent implements OnInit {

	toys: any[] = [];

	constructor(
		private authService: AuthService,
		private global: GlobalService,
		private toyService: ToyService,
	) {
	}

	get role() {
		return this.global.role;
	}

	ngOnInit(): void {
		this.authService.getUser();

		this.toyService.toySubject.subscribe(value => {
			this.toys = value.toys;
		})
		this.toyService.findAll();
	}

}
