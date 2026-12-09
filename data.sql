INSERT INTO SERIES(Name, Publisher, Is_OnGoing, End_ISBN, Series_ID)
VALUES
('Naruto', 'Viz Media', FALSE, '9780000000001', 101),
('One Piece', 'Viz Media', TRUE, NULL, 102),
('Madoka Magica', 'Yen Press', FALSE, '9780000000003', 103);

INSERT INTO ARC(Series_ID, Arc_Name, Is_Ongoing, Most_Recent_Book_ISBN, Start_Book_ISBN)
VALUES
(101, 'Training Arc', TRUE, '9780000000001', '9780000000001'),
(102, 'Arlong Park', FALSE, '9780000000002', '9780000000002'),
(103, 'Introduction', TRUE, '9780000000003', '9780000000003');

INSERT INTO BOOK(Author, Series_ID, Date_Published, ISBN, Book_Type, Title, Previous_Book_ISBN, Arc_name)
VALUES
('Masahi Kishimoto', 101, '2024-01-15', '9780000000001', 'Manga', 'Naruto Vol. 1', NULL, 'Training Arc'),
('Eiichiro Oda', 102, '2020-05-10', '9780000000002', 'Manga', 'One Piece Vol. 1', NULL, 'Arlong Park'),
('Gen Urobuchi', 103, '2004-11-27', '9780000000003', 'Light Novel', 'Madoka Magica: The Light Novel Vol. 1', NULL, 'Introduction');

INSERT INTO GENRE(Main_Genre, Sub_Genre, Series_ID)
VALUES
('Ninja', 'Action', 101),
('Adventure', 'Action', 102),
('Magical Girl', 'Apocalypse', 103);

INSERT INTO READER(Name)
VALUES
('Lauren'),
('Evan');

INSERT INTO READING_LIST(Reader_Name, List_Name, Current)
VALUES
('Lauren', 'Currently Reading', '9780000000003'),
('Evan', 'Reading', '9780000000001');

INSERT INTO READING_LIST_COMPLETED(Completed_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name)
VALUES
('9780000000001', 'Currently Reading', 'Lauren'),
('9780000000002', 'Reading', 'Evan');

INSERT INTO READING_LIST_PLANNING(Planned_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name)
VALUES
('9780000000002', 'Currently Reading', 'Lauren'),
('9780000000003', 'Reading', 'Evan');

ALTER TABLE BOOK_PART_OF_READING_LIST
MODIFY Completed_Book_ISBN VARCHAR(13);

INSERT INTO BOOK_PART_OF_READING_LIST(ISBN, Completed_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name)
VALUES
('9780000000003', '9780000000003', 'Currently Reading', 'Lauren'),
('9780000000001', '9780000000001', 'Reading', 'Evan');