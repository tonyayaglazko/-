import {Component, OnInit} from '@angular/core';
import {AuthService} from "../auth/auth.service";
import {GlobalService} from "../global.service";
import {StoreService} from "./store.service";
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {NgIf} from "@angular/common";

@Component({
	selector: 'app-store',
	standalone: true,
	imports: [
		ReactiveFormsModule,
		NgIf
	],
	templateUrl: './store.component.html',
})
export class StoreComponent implements OnInit {

	stores: any[] = []

	storeFormGroup = new FormGroup({
		name: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		address: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		tel: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		timeStart: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
		timeStop: new FormControl("", [Validators.required, Validators.minLength(1), Validators.maxLength(255)]),
	})
	files: any = null;

	checkSubmit(): boolean {
		if (this.storeFormGroup.invalid) return false;
		if (this.files === null) return false;

		return true;
	}

	constructor(
		private authService: AuthService,
		private global: GlobalService,
		private storeService: StoreService,
	) {
	}

	get role() {
		return this.global.role;
	}

	ngOnInit(): void {
		this.authService.getUser();

		this.storeService.storeSubject.subscribe(value => {
			this.stores = value.stores;
		})
		this.storeService.findAll();
	}

	save() {
		this.storeService.save(this.storeFormGroup.value, this.files);
	}

	delete(id: number) {
		this.storeService.delete(id);
	}

	changeFiles(event: any) {
		this.files = event.target.files;
	}

}
