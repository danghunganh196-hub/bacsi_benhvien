package com.example.benh_vien.Controller;


import com.example.benh_vien.Model.BacSi;
import com.example.benh_vien.Model.BenhVien;
import com.example.benh_vien.Repository.BacSiRepository;
import com.example.benh_vien.Repository.BenhVienRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "bacSiController", value = {
        "/bac-si/hien-thi",
        "/bac-si/sua",
        "/bac-si/them",
        "/bac-si/view-update",
        "/bac-si/xoa"
})
public class BacSiController extends HttpServlet {
    BacSiRepository bacSiRepository = new BacSiRepository();
    BenhVienRepository benhVienRepository = new BenhVienRepository();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if(uri.contains("hien-thi")){
            hienThi(req,resp);
        }else if(uri.contains("view-update")){
            viewUPD(req,resp);
        }else if(uri.contains("xoa")){
            xoa(req,resp);
        }
    }

    private void xoa(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        bacSiRepository.xoa(id);
        req.setAttribute("listBacSi",bacSiRepository.getAll());
        req.setAttribute("listBenhVien",benhVienRepository.getAll());
        req.getRequestDispatcher("/view/hien-thi.jsp").forward(req,resp);
    }

    private void viewUPD(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));

        BacSi bacSi = bacSiRepository.getByID(id);

        req.setAttribute("bs", bacSi);
        req.setAttribute("listBacSi",bacSiRepository.getAll());
        req.setAttribute("listBenhVien",benhVienRepository.getAll());
        req.getRequestDispatcher("/view/view-update.jsp").forward(req,resp);
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listBacSi",bacSiRepository.getAll());
        req.setAttribute("listBenhVien",benhVienRepository.getAll());
        req.getRequestDispatcher("/view/hien-thi.jsp").forward(req,resp);
    }



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if(uri.contains("sua")){
            sua(req,resp);
        }else if(uri.contains("them")){
            them(req,resp);
        }
    }

    private void them(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer idbv = Integer.valueOf(req.getParameter("idbv"));
        BenhVien benhVien = benhVienRepository.getByID(idbv);

        String tenBacSi = req.getParameter("tenBacSi");
        Integer tuoi = Integer.valueOf(req.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(req.getParameter("gioiTinh"));

        BacSi bacSi = new BacSi(null,tenBacSi,tuoi,gioiTinh,benhVien);

        bacSiRepository.them(bacSi);

        resp.sendRedirect("/bac-si/hien-thi");
    }

    private void sua(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer idbv = Integer.valueOf(req.getParameter("idbv"));
        BenhVien benhVien = benhVienRepository.getByID(idbv);

        Integer id = Integer.valueOf(req.getParameter("id"));
        String tenBacSi = req.getParameter("tenBacSi");
        Integer tuoi = Integer.valueOf(req.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(req.getParameter("gioiTinh"));

        BacSi bacSi = new BacSi(id,tenBacSi,tuoi,gioiTinh,benhVien);

        bacSiRepository.sua(bacSi);

        resp.sendRedirect("/bac-si/hien-thi");
    }
}
