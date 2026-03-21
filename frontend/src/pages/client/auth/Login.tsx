import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { toast } from "sonner";
import LoginForm from "@/components/auth/LoginForm";
import { adminAuthService } from "@/services/admin/admin-auth.service";
import { saveToken } from "@/utils/auth";

const ClientLogin = () => {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(false);

  const handleLogin = async (data: { email: string; password: string;}) => {
    try {
      setLoading(true);

      const token = await adminAuthService.login(data);
      saveToken(token);

      toast.success("Đăng nhập thành công");
      navigate("/admin");
    } catch (error) {
      console.error(error);
      toast.error("Đăng nhập thất bại");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="flex items-center justify-center min-h-screen p-4 bg-slate-100">
      <div className="w-full max-w-md p-6 bg-white shadow rounded-2xl">
        <h1 className="mb-6 text-2xl font-bold text-center">Đăng nhập</h1>

        <LoginForm 
          onSubmit={handleLogin} 
          loading={loading} 
          forgotPasswordText="Quên mật khẩu?"
          forgotPasswordLink="/forgot-password"
        />
      </div>
    </div>
  );
}

export default ClientLogin;