import {Component, OnInit} from '@angular/core';
import {NavigateDirective} from "../../navigate.directive";
import {NgIf} from "@angular/common";
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {AuthService} from "../../auth/auth.service";
import {ActivatedRoute, Router} from "@angular/router";
import {GlobalService} from "../../global.service";
import {ToyService} from "../toy.service";

@Component({
	selector: 'app-toy-update',
	standalone: true,
	imports: [
		NavigateDirective,
		NgIf,
		ReactiveFormsModule
	],
	templateUrl: './toy-update.component.html',
})

export class ToyUpdateComponent implements OnInit {

	id: any;
	toyFormGroup = new FormGroup({
		name: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		price: new FormControl("", [Validators.required, Validators.min(0.01), Validators.max(1000000)]),
		age: new FormControl("", [Validators.required, Validators.min(0), Validators.max(21)]),
		warranty: new FormControl("", [Validators.required, Validators.min(1), Validators.max(100)]),
		description: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(5000)]),
	})

	files: any = null;

	checkSubmit(): boolean {
		if (this.toyFormGroup.invalid) return false;

		return true;
	}

	constructor(
		private authService: AuthService,
		public router: Router,
		private global: GlobalService,
		private toyService: ToyService,
		private activatedRoute: ActivatedRoute,
	) {
	}

	ngOnInit(): void {
		this.authService.getUser().add(() => {
			if (this.global.role !== 'MANAGER') this.router.navigate(['/login'])
		})

		this.activatedRoute.queryParams.subscribe(params => {
			this.id = params['id'];
			this.toyService.find(params['id']).subscribe({
				next: (res: any) => {
					this.toyFormGroup.setValue({
						name: res.data.name,
						price: res.data.price,
						age: res.data.age,
						warranty: res.data.warranty,
						description: res.data.description,
					})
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

	changeFiles(event: any) {
		this.files = event.target.files;
	}

	update() {
		this.toyService.update(this.id, this.toyFormGroup.value, this.files);
	}

}
