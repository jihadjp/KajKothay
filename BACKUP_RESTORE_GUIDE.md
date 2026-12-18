# KajKothay Database Backup & Recovery Guide

## 1. Automated Database Backup (cPanel / mysqldump)

### Command-Line Backup
To create a timestamped database backup:
```bash
mysqldump -u kajkothay_user -p --single-transaction --routines --triggers kajkothay_prod > backup_kajkothay_$(date +%Y%m%d_%H%M%S).sql
```

### cPanel Automated Cron Job
In cPanel > Cron Jobs, add a daily backup task at 2:00 AM:
```bash
0 2 * * * mysqldump -u kajkothay_user -p'DB_PASSWORD' kajkothay_prod > /home/username/backups/db_$(date +\%Y\%m\%d).sql
```

---

## 2. Database Restoration Procedure

1. **Create/Select Target Database**:
   ```sql
   CREATE DATABASE kajkothay_prod DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. **Restore SQL Backup**:
   ```bash
   mysql -u kajkothay_user -p kajkothay_prod < backup_kajkothay_20261219_000000.sql
   ```
3. **Verify Integrity**:
   Run table verification query:
   ```sql
   SELECT table_name, table_rows FROM information_schema.tables WHERE table_schema = 'kajkothay_prod';
   ```

---

## 3. Emergency Recovery Checklist

1. Identify database or deployment failure reason.
2. If schema is corrupted, restore the latest verified `.sql` backup.
3. Re-run `php backend-php/tests/AuditTestSuite.php` to confirm backend operational health.
4. Verify HTTPS certificate and cPanel `.htaccess` file protections.
