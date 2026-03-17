
void main() {
    Scanner sc = new Scanner(System.in);
    List<String> list = new ArrayList<>();

    System.out.print("Mời bạn nhập một chuỗi email: ");
    String input = "caotat23@gmail.com caotat23@gmil.com caotat00@yahoo.com caotat29@gmail.com";

    input = input.trim().replaceAll("\\s+", " ");

    Pattern pattern1 = Pattern.compile("[a-zA-Z] + \\d + @gmail.com");
    Pattern pattern2 = Pattern.compile("[a-zA-Z] + \\d + @yahoo.com");

    for (String value: input.split(" ")){
        System.out.println(value);
        Matcher matcher1 = pattern1.matcher(value);
        Matcher matcher2 = pattern2.matcher(value);

        if (matcher1.matches()) {
            list.add(value);
        }
    }

    Set<String> set = new HashSet<>(list);
    System.out.println("Tổng số email hợp lệ là: " + list.size());

}
