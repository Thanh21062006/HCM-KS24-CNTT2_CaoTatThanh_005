//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Mời bạn nhập một chuỗi để kiểm tra: ");
    String input = sc.nextLine();

    input = input.trim().toLowerCase().replaceAll("\\s+", "");
    System.out.println(input);

    for (String value: input.split(" ")) {
        for (String i: value.split("")) {
            if (i.equals("!") || i.equals("?") || i.equals(":") || i.equals(";") || i.equals(",")) {
                System.out.println("Chuỗi không hợp lệ!");
                return;
            }
        }
    }

    Stack<String> stack = new Stack<>();

    for (String value: input.split("")) {
        stack.push(value);
    }

    String result = "";
    while (stack.isEmpty()) {
        result += stack.pop();
    }

    if(input.equals(result)) {
        System.out.println("true");
    } else {
        System.out.println("false");
    }
}
