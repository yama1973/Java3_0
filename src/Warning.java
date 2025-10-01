class Warning {
    // 注意文表示
    void showPassCaution() {
        System.out.println("******************************************************");
        System.out.println("*  注意：他の人のパスワードを見せないでください！*");
        System.out.println("******************************************************");
    }
    void showFailPass() {
        System.out.println("！パスワードが間違えています！");
    }
    void showLoginRock() {
        System.out.println("×ログイン機能をロックしました×");
    }
}