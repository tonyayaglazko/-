import {Component, OnInit} from '@angular/core';
import {NavigateDirective} from "../../navigate.directive";
import {NgIf} from "@angular/common";
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {AuthService} from "../../auth/auth.service";
import {ActivatedRoute, Router} from "@angular/router";
import {GlobalService} from "../../global.service";
import {ToyService} from "../toy.service";
import {OrderingService} from "../../ordering/ordering.service";
import {AlertService} from "../../alert/alert.service";

@Component({
	selector: 'app-toy-page',
	standalone: true,
	imports: [
		NavigateDirective,
		NgIf,
		ReactiveFormsModule
	],
	templateUrl: './toy-page.component.html',
})

export class ToyPageComponent implements OnInit {

	toy: any = {
		name: ''
	}

	orderingFormGroup = new FormGroup({
		address: new FormControl('', [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		date: new FormControl('', [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		contact: new FormControl('', [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
	})

	constructor(
		private authService: AuthService,
		private router: Router,
		private global: GlobalService,
		private activatedRoute: ActivatedRoute,
		private toryService: ToyService,
		private orderingService: OrderingService,
		private alert: AlertService,
	) {
	}

	get role() {
		return this.global.role;
	}

	ngOnInit(): void {
		this.authService.getUser().add(() => {
			if (this.role === 'NOT') this.router.navigate(['/login']);
		})

		this.activatedRoute.queryParams.subscribe(params => {
			this.toryService.find(params['id']).subscribe({
				next: (res: any) => {
					this.toy = res.data;
				},
				error: (e: any) => {
					console.log(e.error);
					if (e.error.code === 404) {
						this.router.navigate(['/error'], {queryParams: {message: e.error.message}});
					}
				}
			})
		})
	}

	delete() {
		this.toryService.delete(this.toy.id);
	}

	ordering() {
		this.orderingService.save(this.orderingFormGroup.value, this.toy.id).subscribe({
			next: () => {
				this.alert.showAlertMessage("Заявка оформлена");
				this.orderingFormGroup.setValue({
					address: '',
					date: '',
					contact: '',
				})
			},
			error: (e: any) => {
				console.log(e.error);
				this.alert.showAlertMessage(e.error.message);
			}
		})
	}
}
