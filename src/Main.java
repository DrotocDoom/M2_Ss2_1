import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        System.out.println("Nhập vào một số nguyên dương: ");
        int n = Integer.parseInt(input.nextLine());
        if (n <= 0){
            System.out.println("Số nhập vào không hợp lệ");
        }
        for (int i = 1; i <= n; i++){
            sum = sum + i;
        }
        System.out.println("Tổng các số từ 1 đến " + n + " là: " + sum);
        input.close();
    }
}