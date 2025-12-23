-- 插入 Subject 表的数据
INSERT INTO subject (id, subject) VALUES
    (1, 'Mathematics'),
    (2, 'English Literature'),
    (3, 'Physics');

-- 插入 User 表的数据
-- 密码都是123456
INSERT INTO user (id, username, password, role, subject_id, status, create_time, update_time, isDelete) VALUES
    (1, 'admin1', 'e3f2c969f9eb952dbb92015c251f8f24', 1, NULL, 1, NOW(), NOW(), 0),
    (2, 'student1', 'e3f2c969f9eb952dbb92015c251f8f24', 2, NULL, 1, NOW(), NOW(), 0),
    (3, 'instructor1', 'e3f2c969f9eb952dbb92015c251f8f24', 3, 1, 1, NOW(), NOW(), 0),
    (4, 'student2', 'e3f2c969f9eb952dbb92015c251f8f24', 2, NULL, 1, NOW(), NOW(), 0);

-- 插入 InformationForm 表的数据
INSERT INTO information_form (id, stu_id, information_form_id, name, gender, subject_id, grade, email, goal, preferred_times, additionalNotes) VALUES
    (1, 2, NULL, 'John Doe', 'Male', 1, 'Grade 7', 'john.doe@example.com', 'Improve math skills', '每周日 18:00-20:00, 每周五 16:00-18:00', 'Needs more practice on algebra'),
    (2, 4, NULL, 'Jane Smith', 'Female', 2, 'Grade 8', 'jane.smith@example.com', 'Enhance literature skills', '每周三 14:00-16:00', 'Focus on poetry analysis');

-- 插入 ClassSchedule 表的数据
INSERT INTO class_schedule (id, stu_id, instr_id, subject_id, time, end_time, create_time) VALUES
    (1, 2, 3, 1, '2024-10-25 10:00:00', '2024-10-25 11:00:00', NOW()),
    (2, 4, 3, 2, '2024-10-26 09:00:00', '2024-10-26 10:00:00', NOW());

-- 插入 Application 表的数据
INSERT INTO application (id, stu_id, instr_id, firsttime, secondtime, thirdtime) VALUES
    (1, 2, 3, '2024-10-28 10:00:00', '2024-10-29 14:00:00', '2024-10-30 16:00:00'),
    (2, 4, 3, '2024-10-31 11:00:00', '2024-11-01 15:00:00', '2024-11-02 17:00:00');

-- 插入 Exercise 表的数据
INSERT INTO exercise (id, stu_id, content, assigned_time, status) VALUES
    (1, 2, 'Math exercise on algebra', NOW(), 0),
    (2, 4, 'Literature analysis on a poem', NOW(), 0);

-- 插入 StudentUpload 表的数据
INSERT INTO student_upload (id, exercise_id, stu_id, upload_time, content) VALUES
    (1, 1, 2, NOW(), 'Completed algebra exercise with corrections'),
    (2, 2, 4, NOW(), 'Poem analysis submission');

-- 插入 Report 表的数据
INSERT INTO report (id, upload_id, report_content, report_time) VALUES
    (1, 1, 'AI-generated report on algebra progress', NOW()),
    (2, 2, 'AI-generated report on literature analysis', NOW());

-- 插入 TeachingRecommendation 表的数据
INSERT INTO teaching_recommendation (id, report_id, instr_id, application_id, recommendation_content, create_time) VALUES
    (1, 1, 3, 1, 'Focus on algebra fundamentals and problem-solving techniques', NOW()),
    (2, 2, 3, 2, 'Review poetic devices and analysis methods', NOW());


