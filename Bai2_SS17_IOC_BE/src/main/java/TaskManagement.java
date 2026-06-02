import java.sql.*;

public class TaskManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/Bai2_SS17_IOC_BE";
    private static final String USER = "postgres";
    private static final String PASS = "oigioioi123";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void addTask(String taskName, String status) {
        String sql = "SELECT add_task(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, taskName);
            pstmt.setString(2, status);
            pstmt.execute();
            System.out.println(">>> Them cong viec thanh cong!");

        } catch (SQLException e) {
            System.out.println("Loi database khi them: " + e.getMessage());
        }
    }

    public void listTasks() {
        String sql = "SELECT id, task_name, status FROM list_tasks()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("DANH SACH TO-DO LIST");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("[%d] %s - Trang thai: %s%n",
                        rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
            if (!hasData) System.out.println("Danh sach hien tai dang trong.");

        } catch (SQLException e) {
            System.out.println("Loi database khi liet ke: " + e.getMessage());
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        String sql = "SELECT update_task_status(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, taskId);
            pstmt.setString(2, status);
            pstmt.execute();
            System.out.println(">>> Cap nhat trang thai thanh cong cho ID: " + taskId);

        } catch (SQLException e) {
            System.out.println("Loi database khi cap nhat: " + e.getMessage());
        }
    }

    public void deleteTask(int taskId) {
        String sql = "SELECT delete_task(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, taskId);
            pstmt.execute();
            System.out.println(">>> Da xoa cong viec co ID: " + taskId);

        } catch (SQLException e) {
            System.out.println("Loi database khi xoa: " + e.getMessage());
        }
    }

    public void searchTaskByName(String taskName) {
        String sql = "SELECT id, task_name, status FROM search_task_by_name(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, taskName);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("KET QUA TIM KIEM");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("[%d] %s - Trang thai: %s%n",
                        rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
            if (!hasData) System.out.println("Khong tim thay cong viec nao khop voi tu khoa!");

        } catch (SQLException e) {
            System.out.println("Loi database khi tim kiem: " + e.getMessage());
        }
    }

    public void taskStatistics() {
        String sql = "SELECT status_name, total_count FROM task_statistics()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("THONG KE TO-DO LIST");
            while (rs.next()) {
                System.out.printf("- %s: %d cong viec%n",
                        rs.getString("status_name"), rs.getLong("total_count"));
            }

        } catch (SQLException e) {
            System.out.println("Loi database khi thong ke: " + e.getMessage());
        }
    }
}