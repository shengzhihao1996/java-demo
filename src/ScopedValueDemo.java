// ===== JDK 25 系列 3/4：Scoped Values（JEP 506，正式版）=====
//
// 比 ThreadLocal 更适合虚拟线程的线程内传值方式：
//   - 不可变，只能读
//   - 有明确作用域，出了作用域自动清理，无内存泄漏风险
//   - 虚拟线程的共享成本远低于 ThreadLocal

import java.util.concurrent.Executors;

public class ScopedValueDemo {

    // 声明一个 scoped value 的"键"
    static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) throws Exception {
        // try-with-resources 关闭时会等待所有虚拟线程结束
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 3; i++) {
                String user = "user-" + i;

                executor.submit(() ->
                        // 只在 run() 的作用域内，USER 才有值
                        ScopedValue.where(USER, user).run(() -> {
                            try {
                                Thread.sleep(50); // 模拟业务耗时
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                            }
                            IO.println(Thread.currentThread().getName()
                                    + " 读取到用户：" + USER.get());
                        }));
            }
        }

        // 作用域之外：未绑定，get() 会直接抛异常
        IO.println("作用域外 USER.isBound() = " + USER.isBound());
    }
}
