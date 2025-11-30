import {Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {GlobalService} from "../global.service";

@Injectable({
	providedIn: 'root'
})
export class StatsService {

	constructor(
		private http: HttpClient,
		private global: GlobalService
	) {
	}

	orderingStatuses() {
		return this.http.get(
			this.global.backendURL + '/stats/orderingStatuses',
			{headers: this.global.headersToken}
		);
	}

	orderingsDoneReject() {
		return this.http.get(
			this.global.backendURL + '/stats/orderingsDoneReject',
			{headers: this.global.headersToken}
		);
	}

}
