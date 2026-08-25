USE collabx;

INSERT INTO projects (project_name, description, created_by) VALUES
('Campus Connect', 'A platform for students to collaborate on campus activities.', 'kumarsharmaayush565@gmail.com'),
('Skill Swap', 'Exchange skills and learn from other developers.', 'zabir0984@gmail.com'),
('Event Planner', 'Plan and manage college events online.', 'sd'),
('Study Buddy', 'Find study partners and share notes.', 'Rohit'),
('Food Delivery App', 'A simple food ordering and delivery application.', 'Mohit'),
('Expense Tracker', 'Track personal expenses and monthly budgets.', 'Ayush'),
('Fitness Coach', 'Manage workouts, goals and fitness progress.', 'kumarsharmaayush565@gmail.com'),
('Book Exchange', 'Buy, sell and exchange used books.', 'zabir0984@gmail.com'),
('Job Board', 'Connect students with internships and jobs.', 'sd'),
('Chat Application', 'Real-time messaging application for teams.', 'ROhit'),
('Online Quiz', 'Create and participate in online quizzes.', 'Mohit'),
('Portfolio Builder', 'Build and publish a developer portfolio.', 'Ayush'),
('Travel Planner', 'Plan trips, places and travel budgets.', 'kumarsharmaayush565@gmail.com'),
('Local Services', 'Find trusted services in your local area.', 'zabir0984@gmail.com'),
('Weather Dashboard', 'Display weather information for different cities.', 'sd'),
('Notes Manager', 'Create, organize and search personal notes.', 'ROhit'),
('Music Playlist', 'Create and share collaborative playlists.', 'Mohit'),
('Blood Donor Network', 'Connect blood donors with people in need.', 'Ayush'),
('Library Manager', 'Manage books, members and issue records.', 'kumarsharmaayush565@gmail.com'),
('Task Manager', 'Organize team tasks and project deadlines.', 'zabir0984@gmail.com');

INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Campus Connect';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Campus Connect';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Skill Swap';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'HTML' FROM projects WHERE project_name = 'Event Planner';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'CSS' FROM projects WHERE project_name = 'Event Planner';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'JavaScript' FROM projects WHERE project_name = 'Study Buddy';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Food Delivery App';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Food Delivery App';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Expense Tracker';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'JavaScript' FROM projects WHERE project_name = 'Fitness Coach';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'React' FROM projects WHERE project_name = 'Book Exchange';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Job Board';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'JavaScript' FROM projects WHERE project_name = 'Chat Application';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Node.js' FROM projects WHERE project_name = 'Chat Application';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'HTML' FROM projects WHERE project_name = 'Online Quiz';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'JavaScript' FROM projects WHERE project_name = 'Portfolio Builder';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Travel Planner';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Local Services';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'JavaScript' FROM projects WHERE project_name = 'Weather Dashboard';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Notes Manager';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'React' FROM projects WHERE project_name = 'Music Playlist';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Blood Donor Network';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Library Manager';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'Java' FROM projects WHERE project_name = 'Task Manager';
INSERT INTO project_skills (project_id, skill_name)
SELECT id, 'MySQL' FROM projects WHERE project_name = 'Task Manager';

SELECT COUNT(*) AS total_projects FROM projects;
SELECT COUNT(*) AS total_project_skills FROM project_skills;
