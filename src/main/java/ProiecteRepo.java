import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProiecteRepo {

    public List<String> getAllProjectsName(){
        String sql = "select nume from proiecte";
        List<String> projectsName = new ArrayList<>();
        try {
            Connection connection = DataBase.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                projectsName.add(rs.getString("nume"));
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return projectsName;
    }
}
