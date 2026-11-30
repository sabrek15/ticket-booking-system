CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE INDEX IF NOT EXISTS idx_events_fuzzy_search_gin
ON events
USING gin ((name || ' ' || coalesce(description, '') || ' ' || venue) gin_trgm_ops);
