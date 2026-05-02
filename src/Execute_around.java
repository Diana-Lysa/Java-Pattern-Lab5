import java.util.function.Supplier;

public class Execute_around {


    public static void withLogging(String taskName, Runnable task) {
        System.out.println("[START] Виконується завдання: " + taskName);
        long start = System.currentTimeMillis();
        try {
            task.run();
        } catch (Exception e) {
            System.err.println("[ERROR] Помилка під час виконання '" + taskName + "': " + e.getMessage());
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("[FINISH] " + taskName + " завершено за " + (end - start) + " мс.\n");
        }
    }


    public static <T> T computeWithTimer(String taskName, Supplier<T> task) {
        System.out.println("[PROFILING] Обчислення для: " + taskName);
        long start = System.nanoTime();
        try {
            return task.get();
        } finally {
            long end = System.nanoTime();
            System.out.println("[RESULT] " + taskName + " обчислено за " + (end - start) / 1_000_000.0 + " мс.\n");
        }
    }

    public static class DatabaseSession {
        private DatabaseSession() { System.out.println("[DB] З'єднання відкрито."); }
        public void query(String sql) { System.out.println("[DB] Виконується запит: " + sql); }
        private void close() { System.out.println("[DB] З'єднання закрито."); }

        public static void execute(java.util.function.Consumer<DatabaseSession> block) {
            DatabaseSession session = new DatabaseSession();
            try {
                block.accept(session);
            } finally {
                session.close();
            }
        }
    }
}