package reports;

import reports.decorators.*;
import java.time.LocalDate;

public class MainReports {
    public static void main(String[] args) {
        IReport report =
                new PdfExportDecorator(
                        new CsvExportDecorator(
                                new SortingDecorator(
                                        new DateFilterDecorator(
                                                new SalesReport(),
                                                LocalDate.of(2025, 10, 1),
                                                LocalDate.of(2025, 10, 31)
                                        ),
                                        "date"
                                )
                        )
                );

        System.out.println(report.generate());

        // Пример другой комбинации (пользовательский отчёт + только CSV)
        IReport userCsv = new CsvExportDecorator(new UserReport());
        System.out.println("\n---\n" + userCsv.generate());
    }
}
