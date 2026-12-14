package com.foilen.smalltools.tools;

import com.foilen.smalltools.exception.SmallToolsException;

/**
 * To help converting space values to Long.
 */
public class SpaceConverterTools {

    /**
     * 1 KB = 1000 bytes
     */
    static public long KB = 1000L;
    /**
     * 1 MB = 1000 KB
     */
    static public long MB = 1000 * KB;
    /**
     * 1 GB = 1000 MB
     */
    static public long GB = 1000 * MB;
    /**
     * 1 TB = 1000 GB
     */
    static public long TB = 1000 * GB;

    /**
     * 1 KiB = 1024 bytes
     */
    static public long KIB = 1024L;
    /**
     * 1 MiB = 1024 KiB
     */
    static public long MIB = 1024 * KIB;
    /**
     * 1 GiB = 1024 MiB
     */
    static public long GIB = 1024 * MIB;
    /**
     * 1 TiB = 1024 GiB
     */
    static public long TIB = 1024 * GIB;

    /**
     * Convert the value to its biggest unit with 2 decimals. (e.g: 123000 will become 123K ; 1230000 will become 1.23M)
     *
     * @param bytes the amount of bytes
     * @return the value with its unit
     */
    static public String convertToBiggestBUnit(Long bytes) {
        if (bytes == null) {
            return null;
        }

        String unit = "B";
        double main = bytes;

        if (bytes >= TB) {
            unit = "T";
            main = main / TB;
        } else if (bytes >= GB) {
            unit = "G";
            main = main / GB;
        } else if (bytes >= MB) {
            unit = "M";
            main = main / MB;
        } else if (bytes >= KB) {
            unit = "K";
            main = main / KB;
        }

        return formatWithUnit(main, unit);
    }

    /**
     * Convert the value to its biggest IEC binary unit with 2 decimals. (e.g: 126976 will become 124KiB ; 1258291 will become 1.2MiB)
     *
     * @param bytes the amount of bytes
     * @return the value with its unit
     */
    static public String convertToBiggestIBUnit(Long bytes) {
        if (bytes == null) {
            return null;
        }

        String unit = "B";
        double main = bytes;

        if (bytes >= TIB) {
            unit = "TiB";
            main = main / TIB;
        } else if (bytes >= GIB) {
            unit = "GiB";
            main = main / GIB;
        } else if (bytes >= MIB) {
            unit = "MiB";
            main = main / MIB;
        } else if (bytes >= KIB) {
            unit = "KiB";
            main = main / KIB;
        }

        return formatWithUnit(main, unit);
    }

    /**
     * Round to 2 decimals, remove trailing zeros and append the unit.
     */
    static private String formatWithUnit(double main, String unit) {
        main *= 100;
        main = Math.round(main) / 100.0;

        String text = String.valueOf(main);
        int dotPos = text.indexOf('.');
        if (dotPos != -1) {
            int maxDecimalPos = Math.min(text.length(), dotPos + 3);
            while (text.charAt(maxDecimalPos - 1) == '.' || text.charAt(maxDecimalPos - 1) == '0') {
                --maxDecimalPos;
                if (text.charAt(maxDecimalPos) == '.') {
                    break;
                }
            }
            text = text.substring(0, maxDecimalPos);
        }

        return text + unit;
    }

    /**
     * Convert text like "15k", "15 k", "15 kB", "15 kb" to its {@link Long} representation (always bytes; not bits).
     *
     * <ul>
     * <li>Support "B", "K", "M", "G" and "T" (powers of 1000)</li>
     * <li>Support "B", "kB", "mB", "gB" and "tB" (powers of 1000)</li>
     * <li>Support "B", "kiB", "miB", "giB" and "tiB" (powers of 1024)</li>
     * <li>It is case insensitive, that's why it will never give bits, but always bytes</li>
     * </ul>
     *
     * @param space the text space
     * @return the amount of bytes
     */
    static public long convertToBytes(String space) {
        boolean inNum = true;
        String spaceLower = space.toLowerCase();
        String numeric = "";
        String unit = "";
        for (int i = 0; i < spaceLower.length(); ++i) {
            char current = spaceLower.charAt(i);
            if (inNum) {
                // The numeric part
                if ((current >= '0' && current <= '9') || current == '.') {
                    numeric += current;
                    continue;
                } else {
                    inNum = false;
                }
            }

            // The unit part
            // Skip spaces
            if (current == '\t' || current == ' ') {
                continue;
            } else {
                unit += current;
            }

        }

        // Convert
        try {
            double value = Double.parseDouble(numeric);
            switch (unit) {
                case "":
                case "b":
                    break;
                case "k":
                case "kb":
                    value *= KB;
                    break;
                case "m":
                case "mb":
                    value *= MB;
                    break;
                case "g":
                case "gb":
                    value *= GB;
                    break;
                case "t":
                case "tb":
                    value *= TB;
                    break;

                case "ki":
                case "kib":
                    value *= KIB;
                    break;
                case "mi":
                case "mib":
                    value *= MIB;
                    break;
                case "gi":
                case "gib":
                    value *= GIB;
                    break;
                case "ti":
                case "tib":
                    value *= TIB;
                    break;

                default:
                    throw new SmallToolsException(space + " is an invalid space");
            }
            return (long) value;
        } catch (SmallToolsException e) {
            throw e;
        } catch (Exception e) {
            throw new SmallToolsException(space + " is an invalid space");
        }

    }

}
