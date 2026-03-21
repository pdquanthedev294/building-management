import { loginSchema } from "@/schemas/auth/login.schema";
import type { LoginFormData } from "@/types/auth";
import { useState } from "react";
import { Link } from "react-router-dom";

type Props = {
  onSubmit: (data: LoginFormData) => void;
  loading?: boolean;
  forgotPasswordText?: string;
  forgotPasswordLink?: string;
};

const LoginForm = ({ onSubmit, loading, forgotPasswordText, forgotPasswordLink}: Props) => {
  const [errors, setErrors] = useState<Partial<LoginFormData>>({});

  const [form, setForm] = useState<LoginFormData>({
    email: "",
    password: "",
  });

  const handleChange = (key: keyof LoginFormData, value: string) => {
    setForm((prev) => ({
      ...prev,
      [key]: value,
    }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    const result = loginSchema.safeParse(form);

    if (!result.success) {
      const fieldErrors: Partial<LoginFormData> = {};

      result.error.issues.forEach((err) => {
        const field = err.path[0] as keyof LoginFormData;
        fieldErrors[field] = err.message;
      });

      setErrors(fieldErrors);
      return;
    }
    setErrors({});
    onSubmit(form);
  };

  return (
    <form onSubmit={handleSubmit} className="space-y-4" noValidate>
      <div>
        <label className="block mb-1 text-sm font-medium">Email</label>
        <input
          type="email"
          value={form.email}
          onChange={(e) => handleChange("email", e.target.value)}
          placeholder="Nhập email"
          className="w-full px-3 py-2 border rounded-xl border-border focus:outline-none focus:border-border"
        />
        {errors.email && <p className="text-red-500">{errors.email}</p>}
      </div>

      <div>
        <label className="block mb-1 text-sm font-medium">Password</label>
        <input
          type="password"
          value={form.password}
          onChange={(e) => handleChange("password", e.target.value)}
          placeholder="Nhập password"
          className="w-full px-3 py-2 border rounded-xl border-border focus:outline-none focus:border-border"
        />
        {errors.password && <p className="text-red-500">{errors.password}</p>}
      </div>

      <button
        type="submit"
        disabled={loading}
        className="w-full py-2 text-white rounded-xl bg-violet-600 hover:bg-violet-700"
      >
        {loading ? "Đang đăng nhập..." : "Đăng nhập"}
      </button>

      {forgotPasswordText && (
        <div className="text-right">
          {forgotPasswordLink ? (
            <Link to={forgotPasswordLink} className="text-sm text-violet-600">
              {forgotPasswordText}
            </Link>
          ) : (
            <p className="text-sm text-gray-500">{forgotPasswordText}</p>
          )}
        </div>
      )}
    </form>
  );
};

export default LoginForm;
