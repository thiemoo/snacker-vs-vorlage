import java.sql.*;
import java.util.Scanner;

/**
 * Beschreiben Sie hier die Klasse JSnacker.
 * 
 * @author thiemoo
 * @version 02.12.2026
 */

public class JSnacker {
    private Connection conn;
    private Scanner input = new Scanner(System.in);
    private String enable_consistency = "PRAGMA foreign_keys = true;";
    private String sql_get_snack = "SELECT * FROM snack;";
    private String sql_insert_snack = "INSERT INTO snack (name, UVP, gewicht, kalorien, hName) VALUES (?, ?, ?, ?, ?);";
    private String hersteller_abfrage = "SELECT * FROM hersteller;";

    /**
     * Konstruktor für Objekte der Klasse JSnacker
     */
    public JSnacker(String dbFilePath) {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:" + dbFilePath);
            System.out.println("Connection to " + dbFilePath + " OK");
            enableForeignKeys();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        // Kleine Gemeinheit zum Verstaendnis. So lauefts auf jeden Fall nicht...
        JSnacker js = new JSnacker("snack.db");

        boolean stop = false;
        System.out.println("Snacker DB:");
        System.out.println("-----------");
        while (!stop) {
            System.out.println("a  = Print all Snacks");
            System.out.println("is = Insert new Snack");
            System.out.println("x  = Exit");

            Scanner sc = new Scanner(System.in);
            String l = sc.nextLine();
            if (l.equals("x")) {
                stop = true;
            } else {
                if (l.equals("a"))
                    js.printAllSnacks();
                if (l.equals("is"))
                    js.insertNewSnack();
                System.out.println();
            }

        }

        js.close();
    }

    public void printAllSnacks() {
        try {

            // Hier Ihr Code...
            PreparedStatement pst = conn.prepareStatement(sql_get_snack);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                System.out.println("Name: " + rs.getString("name") 
                + ", Price: " + rs.getDouble("UVP") 
                + " Gewicht: " + rs.getInt("gewicht") 
                + " Kalorien:" + rs.getInt("kalorien")
                + " Hersteller: " + rs.getString("hName"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public int insertNewSnack() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("UVP: ");
            double uvp = Double.parseDouble(sc.nextLine());

            System.out.print("Gewicht: ");
            int gewicht = Integer.parseInt(sc.nextLine());

            System.out.print("Kalorien: ");
            int kalorien = Integer.parseInt(sc.nextLine());

            // vorhandene Hersteller anzeigen
            PreparedStatement pst_hersteller = conn.prepareStatement(hersteller_abfrage);
            ResultSet rs_hersteller = pst_hersteller.executeQuery();
            System.out.println("Vorhandene Hersteller:");
            while (rs_hersteller.next()) {
                System.out.println("  " + rs_hersteller.getString("Name"));
            }

            System.out.print("Hersteller: ");
            String hName = sc.nextLine();

            PreparedStatement pst = conn.prepareStatement(sql_insert_snack);
            pst.setString(1, name);
            pst.setDouble(2, uvp);
            pst.setInt(3, gewicht);
            pst.setInt(4, kalorien);
            pst.setString(5, hName);

            int rowsAffected = pst.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");
            return rowsAffected;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return 0;
        }

    }

    private void enableForeignKeys() {
        try {
            PreparedStatement pst = conn.prepareStatement(enable_consistency);
            pst.execute();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void close() {
        try {
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
