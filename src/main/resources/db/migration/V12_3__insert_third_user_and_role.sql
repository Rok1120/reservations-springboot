INSERT INTO `users` (`id`, `login`, `password`, `firstname`, `lastname`, `email`, `langue`, `role`, `created_at`)
SELECT 3, 'fred', u.password, 'Fred', 'Sull', 'fred@sull.com', 'fr', 'MEMBER', NOW()
FROM `users` u
WHERE u.id = 1;

INSERT INTO `user_role` (`id`, `user_id`, `role_id`) VALUES
    (NULL, 3, 3);

--fichier que j'ai fait en + au lieu de modif mon v2-2.