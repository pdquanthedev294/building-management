import apiPublic from "@/lib/apiPublic";
import type { LoginFormData } from "@/types/auth";

export const adminAuthService = {
  login: async (data:  LoginFormData) : Promise<string> => {
    const res = await apiPublic.post("/auth/users/login", data);
    return res.data;
  },
}