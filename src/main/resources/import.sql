-- 1. INSERTION DES MATIÈRES (M1 SIGL)
INSERT INTO matiere (code, nom, coef) VALUES ('INF461', 'Principes et processus du génie logiciel', 7);
INSERT INTO matiere (code, nom, coef) VALUES ('INF465', 'Modélisation des systèmes d''information', 6);
INSERT INTO matiere (code, nom, coef) VALUES ('INF463', 'Programmation Java sous CMS', 5);
INSERT INTO matiere (code, nom, coef) VALUES ('INF467', 'Urbanisation des systèmes d''informations', 6);
INSERT INTO matiere (code, nom, coef) VALUES ('INF469', 'Les systèmes ERP', 5);
INSERT INTO matiere (code, nom, coef) VALUES ('INF471', 'Principes des réseaux de télécommunication', 7);

-- 2. INSERTION DES 5 ÉTUDIANTS
INSERT INTO etudiant (matricule, nom, prenom, age) VALUES ('22V2385', 'KEKEUNOU', 'Rick Yann', 23);
INSERT INTO etudiant (matricule, nom, prenom, age) VALUES ('22V1042', 'EKANI', 'Jean-Pierre', 24);
INSERT INTO etudiant (matricule, nom, prenom, age) VALUES ('22V5091', 'NGONO', 'Marie Thérèse', 22);
INSERT INTO etudiant (matricule, nom, prenom, age) VALUES ('22V3314', 'BELLA', 'Brenda', 21);
INSERT INTO etudiant (matricule, nom, prenom, age) VALUES ('22V7780', 'FOTSO', 'Christian', 25);

-- 3. NOTES POUR CHAQUE ÉTUDIANT (6 notes par personne)
-- Rick Yann (Major potentiel)
INSERT INTO note (etudiant_matricule, matiere_code, valeur) VALUES ('22V2385', 'INF461', 16), ('22V2385', 'INF465', 15), ('22V2385', 'INF463', 18), ('22V2385', 'INF467', 14), ('22V2385', 'INF469', 17), ('22V2385', 'INF471', 15);
-- Ekani
INSERT INTO note (etudiant_matricule, matiere_code, valeur) VALUES ('22V1042', 'INF461', 12), ('22V1042', 'INF465', 13), ('22V1042', 'INF463', 11), ('22V1042', 'INF467', 10), ('22V1042', 'INF469', 12), ('22V1042', 'INF471', 11);
-- Ngono
INSERT INTO note (etudiant_matricule, matiere_code, valeur) VALUES ('22V5091', 'INF461', 09), ('22V5091', 'INF465', 08), ('22V5091', 'INF463', 10), ('22V5091', 'INF467', 07), ('22V5091', 'INF469', 09), ('22V5091', 'INF471', 08);
-- Brenda (Admise)
INSERT INTO note (etudiant_matricule, matiere_code, valeur) VALUES ('22V3314', 'INF461', 14), ('22V3314', 'INF465', 13), ('22V3314', 'INF463', 15), ('22V3314', 'INF467', 12), ('22V3314', 'INF469', 14), ('22V3314', 'INF471', 13);
-- Fotso
INSERT INTO note (etudiant_matricule, matiere_code, valeur) VALUES ('22V7780', 'INF461', 11), ('22V7780', 'INF465', 10), ('22V7780', 'INF463', 09), ('22V7780', 'INF467', 11), ('22V7780', 'INF469', 10), ('22V7780', 'INF471', 09);