import { toPersianDigits } from "@/lib/shamsi";

export const APP_VERSION: string =
  typeof __APP_VERSION__ !== "undefined" ? __APP_VERSION__ : "8.8.1";

export const APP_VERSION_FA: string = toPersianDigits(APP_VERSION);
