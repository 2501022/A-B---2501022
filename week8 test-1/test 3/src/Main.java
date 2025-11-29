import java.util.Scanner;//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double spend, saving, foodCost, engel;

        System.out.print("지출액을 입력하세요(원): ");
        spend = input.nextDouble();

        System.out.print("저축액을 입력하세요(원): ");
        saving = input.nextDouble();

        foodCost = spend - saving;

        engel = (foodCost / spend) * 100;

        String grade;
        if (engel <= 30)
            grade = "상류층";
        else if (engel <= 50)
            grade = "중산층";
        else
            grade = "하류층";

        System.out.printf("식생활비 : %.0f원%n", foodCost);
        System.out.printf("엔겔지수 : %.2f%%%n", engel);
        System.out.printf("계층 판정 : %s%n", grade);
    }
}