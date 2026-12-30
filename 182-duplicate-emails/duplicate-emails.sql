#SELECT email AS Email
SELECT email AS Email
FROM Person
GROUP BY email
HAVING COUNT(email) > 1;

