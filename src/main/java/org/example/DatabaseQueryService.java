package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DatabaseQueryService {

    private String readSql(String file) {

        InputStream stream = getClass()
                .getClassLoader()
                .getResourceAsStream(file);

        if (stream == null) {
            throw new RuntimeException("SQL file not found: " + file);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            return reader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Error reading SQL file: " + file, e);
        }
    }

    public List<Project> findProjectsByClientId(long clientId) {

        List<Project> result = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();

            String sql = readSql("sql/find_projects_by_client_id.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setLong(1, clientId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        result.add(new Project(
                                rs.getLong("id"),
                                rs.getString("name")
                        ));
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public List<Client> findClientById(long id) {

        List<Client> result = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();

            String sql = readSql("sql/find_client_by_id.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setLong(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        result.add(new Client(
                                rs.getLong("id"),
                                rs.getString("name")
                        ));
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {

        List<MaxProjectCountClient> result = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();
            String sql = readSql("sql/find_max_projects_client.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    result.add(new MaxProjectCountClient(
                            rs.getString("name"),
                            rs.getInt("project_count")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }

    public List<Client> findAllClients() {

        List<Client> clients = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();
            String sql = readSql("sql/find_all_clients.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    clients.add(new Client(
                            rs.getLong("id"),
                            rs.getString("name")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return clients;
    }

    public List<Project> findAllProjects() {

        List<Project> projects = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();
            String sql = readSql("sql/find_all_projects.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    projects.add(new Project(
                            rs.getLong("id"),
                            rs.getString("name")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return projects;
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {

        List<MaxSalaryWorker> workers = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();
            String sql = readSql("sql/find_max_salary_worker.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    workers.add(new MaxSalaryWorker(
                            rs.getInt("salary"),
                            rs.getString("name")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return workers;
    }

    public List<LongestProject> findLongestProject() {

        List<LongestProject> projects = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();
            String sql = readSql("sql/find_longest_project.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    projects.add(new LongestProject(
                            rs.getString("name"),
                            rs.getInt("month_count")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return projects;
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {

        List<YoungestEldestWorker> workers = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();

            String sql = readSql("sql/find_youngest_eldest_workers.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    workers.add(new YoungestEldestWorker(
                            rs.getString("type"),
                            rs.getString("name"),
                            rs.getDate("birthday")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return workers;
    }

    public List<ProjectPrice> printProjectPrices() {

        List<ProjectPrice> prices = new ArrayList<>();

        try {
            Connection conn = Database.getInstance().getConnection();

            String sql = readSql("sql/print_project_prices.sql");

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    prices.add(new ProjectPrice(
                            rs.getString("name"),
                            rs.getInt("price")
                    ));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return prices;
    }
}