import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {GlobalService} from "../global.service";
import {AlertService} from "../alert/alert.service";
import {BehaviorSubject} from "rxjs";

@Injectable({
	providedIn: 'root'
})
export class StoreService {

	storeSubject = new BehaviorSubject<any>({
		stores: [],
	});

	constructor(
		private http: HttpClient,
		private global: GlobalService,
		private alert: AlertService,
	) {
	}

	private get url() {
		return this.global.backendURL + '/stores';
	}

	private error(e: any) {
		console.log(e.error);
		this.alert.showAlertMessage(e.error.message);
	}

	findAll() {
		this.http.get(
			this.url,
		).subscribe({
			next: (res: any) => this.storeSubject.next({
				...this.storeSubject.value,
				stores: res.data,
			}),
			error: (e: any) => this.error(e)
		})
	}

	save(store: any, files: any) {
		this.http.post(
			this.url,
			JSON.stringify(store),
			{headers: this.global.headersJsonToken}
		).subscribe({
			next: (res: any) => this.updateImg(res.data.id, files),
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
			next: (res: any) => this.storeSubject.next({
				...this.storeSubject.value,
				stores: [res.data, ...this.storeSubject.value.stores],
			}),
			error: (e: any) => this.error(e)
		})
	}

	delete(id: number) {
		this.http.delete(
			this.url + `/${id}`,
			{headers: this.global.headersToken}
		).subscribe({
			next: () => {
				let stores = this.storeSubject.value.stores;
				stores = stores.filter((i: any) => i.id !== id);
				this.storeSubject.next({
					...this.storeSubject.value,
					stores: stores,
				})
			},
			error: (e: any) => this.error(e)
		})
	}

}
