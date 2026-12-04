// ===== JDK 25 系列 1/4：紧凑源文件 + 实例 main 方法（JEP 512，正式版）=====
//
// 这个文件是一个"紧凑源文件"：
//   1) 不需要写 class 声明，一个 .java 文件就是一个可运行的程序
//   2) main 不需要是 static，参数 String[] 也可以省略
//   3) java.lang 自动导入，java.lang.IO 的 println 直接可用
//   4) 直接 `java Hello.java` 即可运行，不用先 javac

void main() {
    IO.println("Hello, JDK " + Runtime.version().feature() + "!");
    IO.println("同一个文件里也可以声明辅助类：");
    IO.println("  " + new Meetup("JDK 25 演示", "周五 19:00"));
}

// 紧凑源文件里同样可以声明顶层类型，作为辅助
record Meetup(String name, String time) {}
