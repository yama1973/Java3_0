import java.util.Scanner;

// Mainメソッドを持つクラス
public class JudgePass {
    public static void main(String[] args) {
        String CorrectPass = "abcd1234";  // 正しいパスワード
        Scanner scanner = new Scanner(System.in);
        Warning warning = new Warning();

        int attempts = 3;  // 入力回数の上限

        while (attempts > 0) {
            // 注意喚起
            warning.showPassCaution();

            // 入力受付
            System.out.print("パスワードを入力してください：");
            String input = scanner.nextLine();

            // 判定
            if (input.equals(CorrectPass)) {
                System.out.println("ログインに成功しました");
                break;  // 成功したら終了
            } else {
                attempts--; // 残り回数を減らす
                warning.showFailPass();

                if (attempts > 0) {
                    System.out.println("あと " + attempts + " 回入力可能です");
                } else {
                    warning.showLoginRock(); // ロックメッセージ
                }
            }
        }
        scanner.close();
    }
}
