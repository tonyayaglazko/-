import {Routes} from '@angular/router';
import {MainComponent} from "./main/main.component";
import {LoginComponent} from "./auth/login/login.component";
import {RegComponent} from "./auth/reg/reg.component";
import {UserComponent} from "./user/user.component";
import {ErrorComponent} from "./error/error.component";
import {StatsComponent} from "./stats/stats.component";
import {StoreComponent} from "./store/store.component";
import {ToyComponent} from "./toy/toy.component";
import {ToyAddComponent} from "./toy/toy-add/toy-add.component";
import {ToyPageComponent} from "./toy/toy-page/toy-page.component";
import {ToyUpdateComponent} from "./toy/toy-update/toy-update.component";
import {OrderingComponent} from "./ordering/ordering.component";

export const routes: Routes = [
	{path: "", component: MainComponent},

	{path: "reg", component: RegComponent},
	{path: "login", component: LoginComponent},

	{path: "users", component: UserComponent},

	{path: "toy", component: ToyPageComponent},
	{path: "toys", component: ToyComponent},
	{path: "toy_add", component: ToyAddComponent},
	{path: "toy_update", component: ToyUpdateComponent},

	{path: "stores", component: StoreComponent},

	{path: "orderings", component: OrderingComponent},

	{path: "stats", component: StatsComponent},

	{path: "error", component: ErrorComponent},
	{path: "**", component: ErrorComponent},
];
