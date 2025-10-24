# 🚀 Git Commands - Hướng dẫn Git cho Dự án

## 📌 Tạo Feature Branch (Theo User Rules)

Trước khi bắt đầu code, bạn nên tạo một feature branch:

```powershell
# Tạo và checkout branch mới
git checkout -b feature/restaurant-management-system

# Hoặc nếu muốn tách từng phase:
git checkout -b feature/phase1-models-interfaces
```

## ✅ Commit Changes

Sau khi hoàn thành mỗi phase hoặc tính năng:

```powershell
# Xem trạng thái
git status

# Thêm tất cả files
git add .

# Hoặc thêm từng file/folder cụ thể
git add src/model/
git add src/interfaces/
git add README.md

# Commit với message có ý nghĩa
git commit -m "feat: implement Phase 1 - Model classes and Interfaces"

# Các commit messages gợi ý:
# git commit -m "feat: implement Phase 2 - Business Logic Layer"
# git commit -m "feat: implement Phase 3 - Generic FileManager and File I/O"
# git commit -m "feat: implement Phase 4 - Java Swing GUI"
# git commit -m "feat: add sample data generator and documentation"
# git commit -m "docs: update README and memory.md"
```

## 📤 Push to Remote

```powershell
# Push lần đầu (set upstream)
git push -u origin feature/restaurant-management-system

# Push các lần sau
git push
```

## 🔄 Merge vào Main (Sau khi hoàn thành)

```powershell
# Chuyển về branch main
git checkout main

# Pull changes mới nhất (nếu có)
git pull origin main

# Merge feature branch
git merge feature/restaurant-management-system

# Push lên remote
git push origin main
```

## 🧹 Cleanup (Xóa branch cũ)

```powershell
# Xóa local branch
git branch -d feature/restaurant-management-system

# Xóa remote branch
git push origin --delete feature/restaurant-management-system
```

## 📋 Các Commands Hữu ích

```powershell
# Xem list branches
git branch -a

# Xem commit history
git log --oneline

# Xem changes chưa commit
git diff

# Undo changes chưa stage
git checkout -- <file>

# Undo commit cuối (giữ changes)
git reset --soft HEAD~1

# Xem remote repository
git remote -v
```

## 🎯 Quy trình Recommended

### Cho toàn bộ project (đã hoàn thành):

```powershell
# 1. Tạo branch
git checkout -b feature/restaurant-management-complete

# 2. Add all files
git add .

# 3. Commit
git commit -m "feat: implement complete restaurant management system

- Phase 1: Model classes với Encapsulation
- Phase 2: Business Logic Layer với Manager classes
- Phase 3: Generic FileManager và File I/O
- Phase 4: Java Swing GUI với 7 panels
- Phase 5: Sample data, testing và documentation

Yêu cầu kỹ thuật:
✅ Encapsulation
✅ Interface (IManager, ISearchable, IDataSerializer)
✅ Generic Class (FileManager<T>)
✅ Collection Framework (HashMap, ArrayList)
✅ File I/O (Binary Serialization)"

# 4. Push
git push -u origin feature/restaurant-management-complete

# 5. Merge vào main (nếu cần)
git checkout main
git merge feature/restaurant-management-complete
git push origin main
```

### Cho từng phase riêng biệt:

```powershell
# Phase 1
git checkout -b feature/phase1-foundation
git add src/model/ src/interfaces/
git commit -m "feat: implement Phase 1 - Model classes and Interfaces"
git push -u origin feature/phase1-foundation

# Phase 2
git checkout -b feature/phase2-business-logic
git add src/manager/
git commit -m "feat: implement Phase 2 - Business Logic Layer"
git push -u origin feature/phase2-business-logic

# Phase 3
git checkout -b feature/phase3-file-io
git add src/utils/FileManager.java
git commit -m "feat: implement Phase 3 - Generic FileManager"
git push -u origin feature/phase3-file-io

# Phase 4
git checkout -b feature/phase4-gui
git add src/ui/ src/Main.java
git commit -m "feat: implement Phase 4 - Java Swing GUI"
git push -u origin feature/phase4-gui

# Phase 5
git checkout -b feature/phase5-final
git add src/utils/SampleDataGenerator.java README.md memory.md
git commit -m "feat: add sample data generator and documentation"
git push -u origin feature/phase5-final
```

## ⚠️ Lưu ý Quan trọng

### ❌ KHÔNG BAO GIỜ:
- `git push --force` vào main/master (trừ khi bạn chắc chắn)
- `git reset --hard` mà không backup
- Commit files binary lớn (images, videos)
- Commit sensitive data (passwords, API keys)

### ✅ NÊN:
- Commit thường xuyên với messages rõ ràng
- Pull trước khi push
- Review changes trước khi commit (`git diff`)
- Sử dụng `.gitignore` cho files không cần thiết

## 📝 .gitignore Recommended

Tạo file `.gitignore` với nội dung:

```gitignore
# Compiled class files
*.class
bin/

# Package Files
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# Virtual machine crash logs
hs_err_pid*

# IDE specific files
.vscode/
.idea/
*.iml
.classpath
.project
.settings/

# OS specific
.DS_Store
Thumbs.db

# Data files (optional - nếu không muốn commit data)
# data/*.dat

# Logs
*.log
```

## 🎓 Git Best Practices

1. **Commit Messages Format:**
   - `feat:` - New feature
   - `fix:` - Bug fix
   - `docs:` - Documentation
   - `refactor:` - Code refactoring
   - `test:` - Adding tests
   - `chore:` - Maintenance

2. **Branch Naming:**
   - `feature/` - New features
   - `bugfix/` - Bug fixes
   - `hotfix/` - Urgent fixes
   - `docs/` - Documentation

3. **Commit Often:**
   - Commit sau mỗi tính năng nhỏ hoàn thành
   - Không chờ đến khi hoàn thành toàn bộ project

4. **Pull Requests:**
   - Sử dụng PR trên GitHub/GitLab
   - Request review từ teammates
   - Merge sau khi được approve

---

**Happy coding! 🚀**

