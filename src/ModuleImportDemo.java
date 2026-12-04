// ===== JDK 25 系列 2/4：模块导入声明（JEP 511，正式版）=====
//
// 一行 `import module java.base;`，java.base 模块导出的所有包
// （java.util、java.util.stream、java.time、java.io ...）全部可用，
// 再也不需要写一长串 import。

import module java.base;

public class ModuleImportDemo {
    public static void main(String[] args) {
        // ArrayList / List 来自 java.util
        var names = new ArrayList<>(List.of("Alice", "Bob", "Carol"));
        names.add("Dave");

        // Stream / Collectors 来自 java.util.stream
        String joined = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "));

        // LocalTime 来自 java.time——同样不用额外 import
        IO.println("人数：" + names.size());
        IO.println("大写名单：" + joined);
        IO.println("当前时间：" + LocalTime.now());
    }
}
