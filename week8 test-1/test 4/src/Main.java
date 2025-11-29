import java.util.Scanner;//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double buyPrice;
        double profitRate;
        double taxRate = 0.1;
        double sellPrice;
        double buyTax;
        double sellTax;
        double payTax;

        System.out.print("매입가를 입력하세요(원): ");
        buyPrice = input.nextDouble();

        System.out.print("이익률(%)을 입력하세요: ");
        profitRate = input.nextDouble() / 100.0;

        sellPrice = buyPrice * (1 + profitRate);

        sellTax = sellPrice * taxRate;
        buyTax = buyPrice * taxRate;

        payTax = sellTax - buyTax;

        System.out.printf("매입가 : %.0f원%n", buyPrice);
        System.out.printf("정가(판매가) : %.0f원%n", sellPrice);
        System.out.printf("매출 세액 : %.0f원%n", sellTax);
        System.out.printf("매입 세액 : %.0f원%n", buyTax);
        System.out.printf("납부 세액 : %.0f원%n", payTax);
    }
}