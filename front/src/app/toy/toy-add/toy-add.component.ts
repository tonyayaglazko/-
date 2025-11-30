import {Component, OnInit} from '@angular/core';
import {NavigateDirective} from "../../navigate.directive";
import {NgIf} from "@angular/common";
import {AuthService} from "../../auth/auth.service";
import {Router} from "@angular/router";
import {GlobalService} from "../../global.service";
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {ToyService} from "../toy.service";

@Component({
	selector: 'app-toy-add',
	standalone: true,
	imports: [
		NavigateDirective,
		NgIf,
		ReactiveFormsModule
	],
	templateUrl: './toy-add.component.html',
})

export class ToyAddComponent implements OnInit {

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
		if (this.files === null) return false;

		return true;
	}

	constructor(
		private authService: AuthService,
		public router: Router,
		private global: GlobalService,
		private toyService: ToyService
	) {
	}

	ngOnInit(): void {
		this.authService.getUser().add(() => {
			if (this.global.role !== 'MANAGER') this.router.navigate(['/login'])
		})
	}

	changeFiles(event: any) {
		this.files = event.target.files;
	}

	save() {
		this.toyService.save(this.toyFormGroup.value, this.files);
	}

}
