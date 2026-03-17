//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Mời bạn nhập một chuỗi để kiểm tra: ");
    String input = sc.nextLine();

    Map<String, Integer> map = new HashMap<>();

    input = input.trim().toLowerCase().replaceAll("\\s+", " ");
    System.out.println(input);

    for (String value: input.split(" ")) {
        StringBuilder result = new StringBuilder();
        for (String i: value.split("")) {
            if (i.equals("!") || i.equals("?") || i.equals(":") || i.equals(";") || i.equals(",")) {
                continue;
            }
            result.append(i);
        }
        map.putIfAbsent(result.toString(), 0);
        map.put(result.toString(), map.get(result.toString()) + 1);
    }

    int tempMax = 0;

    for (Map.Entry<String, Integer> i: map.entrySet()) {
        if (i.getValue() > tempMax) {
            tempMax = i.getValue();
        }
    }

    int tempMin = tempMax;
    for (Map.Entry<String, Integer> i: map.entrySet()) {
        if (i.getValue() < tempMin) {
            tempMin = i.getValue();
        }
    }

    System.out.print("Nhiều nhất: ");
    for (Map.Entry<String, Integer> i: map.entrySet()) {
        if(i.getValue().equals(tempMax)) {
            System.out.print(i.getKey() + " ");
        }
    }
    System.out.printf("(%d)lần\n", tempMax);

    System.out.print("Ít nhất: ");
    for (Map.Entry<String, Integer> i: map.entrySet()) {
        if(i.getValue().equals(tempMin)) {
            System.out.print(i.getKey() + " ");
        }
    }
    System.out.printf("(%d)lần\n", tempMin);

    System.out.print("Mời bạn nhập một chuỗi bất kì để kiểm tra: ");
    String checkValue = sc.nextLine();
    if (Objects.equals(checkValue, " ") || checkValue == null) {
        System.out.println("Chuỗi không hợp lệ!");
        return;
    }
    int result = 0;

    for (Map.Entry<String, Integer> i: map.entrySet()) {
        if(i.getKey().equals(checkValue)) {
            result = i.getValue();
        }
    }

    if (result != 0) {
        System.out.printf("Tìm thấy từ %d %s", result, checkValue);
    } else {
        System.out.printf("Không tìm thấy từ %s", checkValue);
    }
}
