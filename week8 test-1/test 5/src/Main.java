import java.util.Scanner;//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int r;
        double volume, surface;
        double pi = 3.141592;

        System.out.print("반지름을 입력하세요: ");
        r = input.nextInt();

        volume = (4.0 / 3.0) * pi * r * r * r;

        surface = 4 * pi * r * r;

        System.out.printf("반지름 : %d%n", r);
        System.out.printf("구의 부피 : %.2f㎤%n", volume);
        System.out.printf("구의 표면적 : %.2f㎠%n", surface);
    }
}