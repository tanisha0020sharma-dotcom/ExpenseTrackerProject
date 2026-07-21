package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Date;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.ss.util.CellRangeAddress;


import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import com.project.dao.UserDAO;
import com.project.model.User;


@WebServlet("/DownloadExpenseServlet")
public class DownloadExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public DownloadExpenseServlet() {
        super();
        
    }
    private void downloadPDF(HttpServletResponse response)
    {
    	response.setContentType("application/pdf");
    	response.setHeader("Content-Disposition", "attachment; filename=Expense_Report.pdf");
    	UserDAO dao=new UserDAO();

		try 
		{
			List<User> list=dao.getLeaderBoard();
			Document document=new Document();

			PdfWriter.getInstance(
			document,
			response.getOutputStream());

			document.open();
			Font titleFont = FontFactory.getFont(
			        FontFactory.HELVETICA_BOLD,
			        18
			);

			Paragraph title =new Paragraph("Expense Report",titleFont);
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);

			document.add(new Paragraph(" "));
			document.add(new Paragraph("Generated On : "+ new Date()));
			PdfPTable table =new PdfPTable(3);

			table.setWidthPercentage(100);
					
			table.addCell("Name");
			table.addCell("Email");
			table.addCell("Total Expense");
					
			double total=0;
			for(User e:list)
			{
				table.addCell(e.getName());

				table.addCell(e.getEmail());

				table.addCell(String.valueOf(e.getTotalExpense()));

				total+=e.getTotalExpense();
			}
			document.add(table);
			document.add(new Paragraph(" "));

			document.add(new Paragraph("Total Expense : ₹"+total));
			document.close();
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    private void downloadExcel(HttpServletResponse response)
    {
        response.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        response.setHeader(
            "Content-Disposition",
            "attachment; filename=Expense_Report.xlsx"
        );

        UserDAO dao = new UserDAO();

        try
        {
            List<User> list = dao.getLeaderBoard();

            // Excel workbook create hogi
            XSSFWorkbook workbook = new XSSFWorkbook();

            // Sheet create hogi
            XSSFSheet sheet = workbook.createSheet("Expense Report");

            // =========================
            // Title Style
            // =========================
            CellStyle titleStyle = workbook.createCellStyle();

            org.apache.poi.ss.usermodel.Font titleFont =
                    workbook.createFont();

            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 18);

            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // =========================
            // Title Row
            // =========================
            Row titleRow = sheet.createRow(0);

            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Expense Report");
            titleCell.setCellStyle(titleStyle);

            // 0 se 2 columns ko merge karega
            sheet.addMergedRegion(
                new CellRangeAddress(0, 0, 0, 2)
            );

            // =========================
            // Generated Date
            // =========================
            Row dateRow = sheet.createRow(1);

            dateRow.createCell(0).setCellValue(
                "Generated On : " + new Date()
            );

            sheet.addMergedRegion(
                new CellRangeAddress(1, 1, 0, 2)
            );

            // =========================
            // Header Style
            // =========================
            CellStyle headerStyle = workbook.createCellStyle();

            org.apache.poi.ss.usermodel.Font headerFont =
                    workbook.createFont();

            headerFont.setBold(true);

            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);

            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // =========================
            // Table Header
            // =========================
            Row headerRow = sheet.createRow(3);

            Cell nameHeader = headerRow.createCell(0);
            nameHeader.setCellValue("Name");
            nameHeader.setCellStyle(headerStyle);

            Cell emailHeader = headerRow.createCell(1);
            emailHeader.setCellValue("Email");
            emailHeader.setCellStyle(headerStyle);

            Cell expenseHeader = headerRow.createCell(2);
            expenseHeader.setCellValue("Total Expense");
            expenseHeader.setCellStyle(headerStyle);

            // =========================
            // Data Rows
            // =========================
            int rowNumber = 4;
            double total = 0;

            for (User user : list)
            {
                Row row = sheet.createRow(rowNumber++);

                row.createCell(0).setCellValue(
                    user.getName()
                );

                row.createCell(1).setCellValue(
                    user.getEmail()
                );

                // Number ki tarah save hoga, String ki tarah nahi
                row.createCell(2).setCellValue(
                    user.getTotalExpense()
                );

                total += user.getTotalExpense();
            }

            // =========================
            // Total Row
            // =========================
            CellStyle totalStyle = workbook.createCellStyle();

            org.apache.poi.ss.usermodel.Font totalFont =
                    workbook.createFont();

            totalFont.setBold(true);
            totalStyle.setFont(totalFont);

            Row totalRow = sheet.createRow(rowNumber + 1);

            Cell totalLabelCell = totalRow.createCell(1);
            totalLabelCell.setCellValue("Total Expense");
            totalLabelCell.setCellStyle(totalStyle);

            Cell totalValueCell = totalRow.createCell(2);
            totalValueCell.setCellValue(total);
            totalValueCell.setCellStyle(totalStyle);

            // Columns ki width content ke according adjust hogi
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);

            // Browser response me Excel write karna
            workbook.write(response.getOutputStream());

            workbook.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    private void downloadCSV(HttpServletResponse response)
    {
        response.setContentType("text/csv");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Expense_Report.csv"
        );

        UserDAO dao = new UserDAO();

        try
        {
            List<User> list = dao.getLeaderBoard();

            PrintWriter writer = response.getWriter();

            // Title
            writer.println("Expense Report");
            writer.println("Generated On," + new Date());
            writer.println();

            // Header
            writer.println("Name,Email,Total Expense");

            double total = 0;

            // Data
            for(User user : list)
            {
                writer.println(
                        user.getName() + "," +
                        user.getEmail() + "," +
                        user.getTotalExpense()
                );

                total += user.getTotalExpense();
            }

            writer.println();
            writer.println(",,");
            writer.println("Total Expense,," + total);

            writer.flush();
            writer.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    private void downloadJSON(HttpServletResponse response)
    {
        response.setContentType("application/json");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Expense_Report.json"
        );

        UserDAO dao = new UserDAO();

        try
        {
            List<User> list = dao.getLeaderBoard();

            PrintWriter writer = response.getWriter();

            writer.println("{");
            writer.println("\"generatedOn\" : \"" + new Date() + "\",");
            writer.println("\"expenses\" : [");

            double total = 0;

            for(int i = 0; i < list.size(); i++)
            {
                User user = list.get(i);

                writer.println("{");
                writer.println("\"name\" : \"" + user.getName() + "\",");
                writer.println("\"email\" : \"" + user.getEmail() + "\",");
                writer.println("\"totalExpense\" : " + user.getTotalExpense());
                writer.print("}");

                if(i != list.size() - 1)
                {
                    writer.println(",");
                }
                else
                {
                    writer.println();
                }

                total += user.getTotalExpense();
            }

            writer.println("],");
            writer.println("\"grandTotal\" : " + total);
            writer.println("}");

            writer.flush();
            writer.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String format=request.getParameter("format");
		switch(format)
		{
			case "pdf":
			{
				downloadPDF(response);
				break;
			}
			case "excel":
			{
				downloadExcel(response);
				break;
			}
			case "csv":
			{
				downloadCSV(response);
				break;
			}
			case "json":
			{
				downloadJSON(response);
				break;
			}
			default:
				request.setAttribute("Dwnld", "App does not support this format.");
				request.setAttribute("Dwnld_type", "error-msg");
				request.getRequestDispatcher("LeaderBoard.jsp").forward(request, response);	
		
		}	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
