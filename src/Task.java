class Task {
    String title;
    String priority;
    String dueDate;
    boolean isDone;

    Task(String title, String priority, String dueDate) {
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isDone = false;
    }

    @Override
    public String toString() {
        return title + "," + priority + "," + dueDate + "," + isDone;
    }

    static Task fromString(String data) {
        String[] parts = data.split(",");
        Task t = new Task(parts[0], parts[1], parts[2]);
        t.isDone = Boolean.parseBoolean(parts[3]);
        return t;
    }
}
