package com.cczn.pms.framework.common.util.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class TimeUtils {

    private static final ZoneId ZONE_ID = ZoneOffset.systemDefault();
    /**
     * 8小时的秒数
     */
    private static final int OFFSET = 8 * 60 * 60;


    /**
     * LocalDateTime -> 秒
     *
     * @param localDateTime localDateTime
     * @return 秒
     */
    public static long toSeconds(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZONE_ID).toEpochSecond();
    }

    /**
     * LocalDateTime -> 毫秒
     * 竟然加了8小时
     *
     * @param localDateTime localDateTime
     * @return 毫秒
     */
    public static long toMilliSecond(LocalDateTime localDateTime) {
        // 比标准实际慢8小时，就是当前的时间了。
        return localDateTime.toInstant(ZoneOffset.ofTotalSeconds(OFFSET)).toEpochMilli();
    }

    public static Date toDate(LocalDateTime ldt) {
        ZonedDateTime zdt = ldt.atZone(ZONE_ID);
        Date date = Date.from(zdt.toInstant());
        return date;
    }

    public static Date toDate(Long timestamp) {
        Date date = new Date(timestamp);

        return date;
    }

    /**
     * 给date增加小时
     *
     * @param dt
     * @return
     */
    public static Date plusMinutes(Date dt, int num) {
        LocalDateTime localDateTime1 = toLocalDate(dt);
        LocalDateTime localDateTime = localDateTime1.plusMinutes(num);
        ZonedDateTime zdt = localDateTime.atZone(ZONE_ID);
        Date date = Date.from(zdt.toInstant());
        return date;
    }

    /**
     * 给date增加小时
     *
     * @param dt
     * @return
     */
    public static Date plusHours(Date dt, int num) {
        LocalDateTime localDateTime1 = toLocalDate(dt);
        LocalDateTime localDateTime = localDateTime1.plusHours(num);
        ZonedDateTime zdt = localDateTime.atZone(ZONE_ID);
        Date date = Date.from(zdt.toInstant());
        return date;
    }

    /**
     * 给date增加天数
     *
     * @param dt
     * @return
     */
    public static Date plusDays(Date dt, int num) {
        LocalDateTime localDateTime1 = toLocalDate(dt);
        LocalDateTime localDateTime = localDateTime1.plusDays(num);
        ZonedDateTime zdt = localDateTime.atZone(ZONE_ID);
        Date date = Date.from(zdt.toInstant());
        return date;
    }

    public static LocalDateTime toLocalDate(Date dt) {
        LocalDateTime ldt = dt.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        return ldt;
    }

    /**
     * 格式化时间yyyy-MM-dd HH:mm:ss
     *
     * @param dt
     * @return
     */
    public static String Formate(Date dt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(dt);
    }

    /**
     * 格式化时间yyyy-MM-dd HH:mm:ss
     *
     * @param dt
     * @return
     */
    public static String Formate(Date dt, String formatStr) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(formatStr);
        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(dt);
    }

    /**
     * 格式化时间不带分隔符 yyyyMMddHHmmss
     *
     * @param dt
     * @return
     */
    public static String FormateNoSplit(Date dt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");

        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(dt);
    }

    /**
     * 格式化时间yyyy-MM-dd HH:mm:ss+0800
     *
     * @param dt
     * @return
     */
    public static String FormateNoTz(Date dt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(dt);
    }

    /**
     * 格式化时间yyyy-MM-dd HH:mm:ss+0800
     *
     * @param ldt
     * @return
     */
    public static String Formate(LocalDateTime ldt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(toDate(ldt));
    }

    public static String FormateNoTZ(LocalDateTime ldt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 格式化日期，时区：东八区
//        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(toDate(ldt));
    }

    public static Date Parse(String datestr) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date date = dateFormat.parse(datestr);
            return date;
        } catch (ParseException e) {
            throw e;
        }

    }

    public static Date Yestoday() {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(Calendar.DATE, -1);
        Date time = instance.getTime();
        return time;
    }
}
