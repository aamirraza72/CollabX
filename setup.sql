-- Create Database
CREATE DATABASE IF NOT EXISTS collabx;
USE collabx;

-- Create registration table
CREATE TABLE IF NOT EXISTS registration (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Create projects table
CREATE TABLE IF NOT EXISTS projects (
    id INT PRIMARY KEY AUTO_INCREMENT,
    project_name VARCHAR(100) NOT NULL,
    description TEXT,
    created_by INT NOT NULL,
    FOREIGN KEY (created_by) REFERENCES registration(id)
);

-- Create project_join_requests table
CREATE TABLE IF NOT EXISTS project_join_requests (
    id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL,
    user_id INT NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    FOREIGN KEY (project_id) REFERENCES projects(id),
    FOREIGN KEY (user_id) REFERENCES registration(id)
);

-- Create project_members table
CREATE TABLE IF NOT EXISTS project_members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL,
    user_id INT NOT NULL,
    FOREIGN KEY (project_id) REFERENCES projects(id),
    FOREIGN KEY (user_id) REFERENCES registration(id)
);

-- Insert sample data for testing
INSERT INTO registration (name, email, password) VALUES 
('Admin', 'admin@example.com', 'admin123'),
('User One', 'user1@example.com', 'pass123'),
('User Two', 'user2@example.com', 'pass123');

INSERT INTO projects (project_name, description, created_by) VALUES 
('Project Alpha', 'First collaborative project', 1),
('Project Beta', 'Second project for testing', 1),
('Project Gamma', 'Machine learning project', 2);
