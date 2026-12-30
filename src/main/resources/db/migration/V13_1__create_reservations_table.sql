CREATE TABLE `reservations` (
                                `id` int(11) NOT NULL AUTO_INCREMENT,
    `representation_id` int(11) NOT NULL,
    `user_id` int(11) NOT NULL,
    `places` int(11) NOT NULL,
    PRIMARY KEY(id)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

ALTER TABLE `reservations`
    ADD KEY `reservations_representation_id` (`representation_id`),
    ADD KEY `reservations_user_id` (`user_id`);

ALTER TABLE `reservations`
    ADD CONSTRAINT `reservations_representation_id` FOREIGN KEY (`representation_id`) REFERENCES `representations` (`id`) ON UPDATE CASCADE ON DELETE RESTRICT,
    ADD CONSTRAINT `reservations_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON UPDATE CASCADE ON DELETE RESTRICT;