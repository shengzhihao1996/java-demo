// ===== JDK 25 系列 4/4：原始类型模式匹配（JEP 507，第三次预览）=====
//
// 编译 / 运行需要 --enable-preview：
//   java --enable-preview PrimitivePatternDemo.java
//
// long 值能"装进 int"时才匹配 case int i，
// 装不进就落到最后的 case long l，不需要手动强转 + 范围判断。

public class PrimitivePatternDemo {
    public static void main(String[] args) {
        IO.println(describe(0L));
        IO.println(describe(42L));
        IO.println(describe(-7L));
        IO.println(describe(5_000_000_000L));
    }

    static String describe(long value) {
        return switch (value) {
            case 0 -> "零";
            case int i when i > 0 -> "正 int：" + i;
            case int i -> "负 int：" + i;
            case long l -> "放不进 int 的 long：" + l;
        };
    }
}
