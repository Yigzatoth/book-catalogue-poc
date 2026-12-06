import createClient from "openapi-fetch";
import type {paths, components} from "./generated/schema";

export const apiClient = createClient<paths>({ baseUrl: "http://localhost:8080"});

export type BookResponse = components["schemas"]["BookResponse"];
export type CreateBookRequest = components["schemas"]["CreateBookRequest"];