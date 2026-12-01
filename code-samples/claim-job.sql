-- Adapted from the JDBC transaction; surrounding persistence omitted.
BEGIN;
SELECT id
FROM extraction_job
WHERE state = 'QUEUED'
ORDER BY created_at, id
LIMIT 1
FOR UPDATE SKIP LOCKED;
-- The application binds the returned id before committing.
UPDATE extraction_job
SET state = 'RUNNING', started_at = now()
WHERE id = :claimed_id AND state = 'QUEUED';
COMMIT;
