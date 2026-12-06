package org.xtext.example.evms;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;

import org.eclipse.xtext.conversion.IValueConverter;
import org.eclipse.xtext.conversion.ValueConverter;
import org.eclipse.xtext.conversion.ValueConverterException;
import org.eclipse.xtext.common.services.DefaultTerminalConverters;
import org.eclipse.xtext.nodemodel.INode;

public class EvmsValueConverterService
        extends DefaultTerminalConverters {

    @ValueConverter(rule = "Date")
    public IValueConverter<Date> Date() {

        return new IValueConverter<Date>() {

            @Override
            public Date toValue(String value, INode node) {
                try {
                    String date = value.substring(
                        1, value.length() - 1
                    );

                    return Date.from(
                        LocalDate.parse(date)
                            .atStartOfDay()
                            .toInstant(ZoneOffset.UTC)
                    );

                } catch (Exception e) {
                    throw new ValueConverterException(
                        "Date invalide : YYYY-MM-DD",
                        node,
                        e
                    );
                }
            }

            @Override
            public String toString(Date value) {
                return "\"" + value.toInstant()
                    .atZone(ZoneOffset.UTC)
                    .toLocalDate() + "\"";
            }
        };
    }
}