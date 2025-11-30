import {Component, OnInit} from '@angular/core';
import {AuthService} from "../auth/auth.service";
import {NavigateDirective} from "../navigate.directive";

@Component({
	selector: 'app-main',
	standalone: true,
	imports: [
		NavigateDirective
	],
	templateUrl: './main.component.html',
})

export class MainComponent implements OnInit {
	constructor(
		private authService: AuthService,
	) {
	}

	ngOnInit(): void {
		this.authService.getUser();
	}
}
