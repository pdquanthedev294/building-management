import { z } from "zod";

export const loginSchema = z.object({
  email: z
    .string()
    .min(1, "Email không được để trống")
    .email("Email không hợp lệ"),

  password: z
    .string()
    .min(5, "Mật khẩu tối thiểu 5 ký tự"),
});