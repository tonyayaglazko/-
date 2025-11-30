import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {GlobalService} from "../global.service";
import {Router} from "@angular/router";
import {AlertService} from "../alert/alert.service";
import {BehaviorSubject} from "rxjs";

@Injectable({
	providedIn: 'root'
})
export class ToyService {

	toySubject = new BehaviorSubject<any>({
		toys: [],
	})

	constructor(
		private http: HttpClient,
		private global: GlobalService,
		private router: Router,
		private alert: AlertService,
	) {
	}

	private get url() {
		return this.global.backendURL + '/toys';
	}

	private error(e: any) {
		console.log(e.error);
		this.alert.showAlertMessage(e.error.message);
	}

	private page(id: number) {
		this.router.navigate(['/toy'], {queryParams: {id: id}});
	}

	findAll() {
		this.http.get(
			this.url,
		).subscribe({
			next: (res: any) => this.toySubject.next({
				...this.toySubject.value,
				toys: res.data,
			}),
			error: (e: any) => this.error(e)
		})
	}

	find(id: number) {
		return this.http.get(
			this.url + `/${id}`,
			{headers: this.global.headersToken}
		);
	}

	save(toy: any, files: any) {
		this.http.post(
			this.url,
			JSON.stringify(toy),
			{headers: this.global.headersJsonToken}
		).subscribe({
			next: (res: any) => this.updateImg(res.data.id, files),
			error: (e: any) => this.error(e)
		})
	}

	update(id: number, toy: any, files: any) {
		this.http.put(
			this.url + `/${id}`,
			JSON.stringify(toy),
			{headers: this.global.headersJsonToken}
		).subscribe({
			next: (res: any) => {
				if (files !== null) this.updateImg(res.data.id, files);
				else this.page(res.data.id);
			},
			error: (e: any) => this.error(e)
		})
	}

	updateImg(id: number, files: any) {
		let formData = new FormData();
		for (let i = 0; i < files.length; i++) {
			formData.append('files', files[i]);
		}
		this.http.patch(
			this.url + `/${id}/img`,
			formData,
			{headers: this.global.headersMultipartToken}
		).subscribe({
			next: (res: any) => this.page(res.data.id),
			error: (e: any) => this.error(e)
		})
	}

	delete(id: number) {
		this.http.delete(
			this.url + `/${id}`,
			{headers: this.global.headersToken}
		).subscribe({
			next: () => this.router.navigate(['/toys']),
			error: (e: any) => this.error(e)
		})
	}
}
