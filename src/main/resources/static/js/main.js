/**
 * 主逻辑JavaScript文件
 *
 * 处理页面交互逻辑
 */

// ==================== 页面初始化 ====================

/**
 * 页面加载完成后执行
 *
 * DOMContentLoaded事件：DOM加载完成后触发（不等待图片等资源）
 */
document.addEventListener('DOMContentLoaded', function() {
    // 加载学生列表
    loadStudents();
    // 加载学生总数
    loadStudentCount();
});

// ==================== 数据加载函数 ====================

/**
 * 加载学生列表
 *
 * @param {array} students - 学生数组（可选，用于搜索结果）
 */
async function loadStudents(students) {
    // 如果没有传入学生数组，则从后端获取
    if (!students) {
        const result = await getAllStudents();
        if (result.code === 200) {
            students = result.data;
        } else {
            alert(result.message);
            return;
        }
    }

    // 获取表格tbody元素
    const tbody = document.getElementById('studentTableBody');

    // 清空表格内容
    tbody.innerHTML = '';

    // 如果没有数据，显示提示信息
    if (students.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="10" style="text-align: center; color: #999; padding: 40px;">
                    暂无数据
                </td>
            </tr>
        `;
        return;
    }

    // 遍历学生数组，生成表格行
    students.forEach((student, index) => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>
                <input type="checkbox" class="student-checkbox" value="${student.id}">
            </td>
            <td>${index + 1}</td>
            <td>${student.name}</td>
            <td>${student.age}</td>
            <td>${student.gender}</td>
            <td>${student.grade}</td>
            <td>${student.major || '-'}</td>
            <td>${student.phone || '-'}</td>
            <td>${student.email || '-'}</td>
            <td>
                <button onclick="editStudent(${student.id})" class="btn btn-primary btn-small">编辑</button>
                <button onclick="deleteStudentConfirm(${student.id})" class="btn btn-danger btn-small">删除</button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

/**
 * 加载学生总数
 */
async function loadStudentCount() {
    const result = await getStudentCount();
    if (result.code === 200) {
        document.getElementById('totalCount').textContent = result.data;
    }
}

// ==================== 搜索功能 ====================

/**
 * 搜索学生（页面点击触发）
 */
async function onSearch() {
    const name = document.getElementById('searchName').value.trim();
    const grade = document.getElementById('searchGrade').value;
    const major = document.getElementById('searchMajor').value.trim();
    let url = '/api/student/search?';
    let arr = [];
    if(name) arr.push(`name=${encodeURIComponent(name)}`);
    if(grade) arr.push(`grade=${encodeURIComponent(grade)}`);
    if(major) arr.push(`major=${encodeURIComponent(major)}`);
    url += arr.join('&');
    try{
        const resp = await fetch(url);
        const data = await resp.json();
        if(data.code === 200){
            loadStudents(data.data);
        }else{
            alert(data.message);
        }
    }catch(err){
        console.error(err);
        alert('搜索请求失败');
    }
}

/**
 * 重置搜索条件
 */
function resetSearch() {
    // 清空搜索输入框
    document.getElementById('searchName').value = '';
    document.getElementById('searchGrade').value = '';
    document.getElementById('searchMajor').value = '';

    // 重新加载所有学生
    loadStudents();
}

// ==================== 新增/编辑功能 ====================

/**
 * 显示新增学生模态框
 */
function showAddModal() {
    // 设置模态框标题
    document.getElementById('modalTitle').textContent = '新增学生';

    // 清空表单
    document.getElementById('studentForm').reset();
    document.getElementById('studentId').value = '';

    // 显示模态框
    document.getElementById('studentModal').style.display = 'block';
}

/**
 * 编辑学生
 *
 * @param {number} id - 学生ID
 */
async function editStudent(id) {
    // 查询学生信息
    const result = await getStudentById(id);

    if (result.code === 200) {
        const student = result.data;

        // 设置模态框标题
        document.getElementById('modalTitle').textContent = '编辑学生';

        // 填充表单数据
        document.getElementById('studentId').value = student.id;
        document.getElementById('name').value = student.name;
        document.getElementById('age').value = student.age;
        document.getElementById('gender').value = student.gender;
        document.getElementById('grade').value = student.grade;
        document.getElementById('major').value = student.major || '';
        document.getElementById('phone').value = student.phone || '';
        document.getElementById('email').value = student.email || '';

        // 显示模态框
        document.getElementById('studentModal').style.display = 'block';
    } else {
        alert(result.message);
    }
}

/**
 * 关闭模态框
 */
function closeModal() {
    document.getElementById('studentModal').style.display = 'none';
}

/**
 * 提交表单（新增或编辑）
 */
async function submitForm() {
    // 获取表单数据
    const studentId = document.getElementById('studentId').value;
    const name = document.getElementById('name').value.trim();
    const age = parseInt(document.getElementById('age').value);
    const gender = document.getElementById('gender').value;
    const grade = document.getElementById('grade').value;
    const major = document.getElementById('major').value.trim();
    const phone = document.getElementById('phone').value.trim();
    const email = document.getElementById('email').value.trim();

    // 表单验证
    if (!name) {
        alert('请输入姓名');
        return;
    }
    if (!age || age < 1 || age > 100) {
        alert('请输入合法的年龄（1-100）');
        return;
    }
    if (!gender) {
        alert('请选择性别');
        return;
    }
    if (!grade) {
        alert('请选择年级');
        return;
    }

    // 构建学生对象
    const student = {
        name,
        age,
        gender,
        grade,
        major,
        phone,
        email
    };

    let result;

    if (studentId) {
        // 编辑模式：添加ID
        student.id = parseInt(studentId);
        result = await updateStudent(student);
    } else {
        // 新增模式
        result = await addStudent(student);
    }

    // 处理结果
    if (result.code === 200) {
        alert(result.message);
        closeModal();  // 关闭模态框
        loadStudents();  // 刷新列表
        loadStudentCount();  // 刷新统计
    } else {
        alert(result.message);
    }
}

// ==================== 删除功能 ====================

/**
 * 删除学生确认
 *
 * @param {number} id - 学生ID
 */
async function deleteStudentConfirm(id) {
    // 弹出确认对话框
    if (confirm('确定要删除该学生吗？')) {
        const result = await deleteStudent(id);

        if (result.code === 200) {
            alert(result.message);
            loadStudents();  // 刷新列表
            loadStudentCount();  // 刷新统计
        } else {
            alert(result.message);
        }
    }
}

/**
 * 批量删除学生
 */
async function batchDelete() {
    // 获取所有选中的复选框
    const checkboxes = document.querySelectorAll('.student-checkbox:checked');

    // 如果没有选中任何学生
    if (checkboxes.length === 0) {
        alert('请先选择要删除的学生');
        return;
    }

    // 收集学生ID
    const ids = Array.from(checkboxes).map(checkbox => parseInt(checkbox.value));

    // 弹出确认对话框
    if (confirm(`确定要删除选中的 ${ids.length} 个学生吗？`)) {
        const result = await batchDeleteStudents(ids);

        if (result.code === 200) {
            alert(result.message);
            loadStudents();  // 刷新列表
            loadStudentCount();  // 刷新统计
            // 取消全选
            document.getElementById('selectAll').checked = false;
        } else {
            alert(result.message);
        }
    }
}

// ==================== 全选功能 ====================

/**
 * 切换全选状态
 */
function toggleSelectAll() {
    // 获取全选复选框的状态
    const selectAll = document.getElementById('selectAll').checked;

    // 获取所有学生复选框
    const checkboxes = document.querySelectorAll('.student-checkbox');

    // 设置所有复选框的状态
    checkboxes.forEach(checkbox => {
        checkbox.checked = selectAll;
    });
}

// ==================== 模态框外部点击关闭 ====================

/**
 * 点击模态框外部关闭模态框
 */
window.onclick = function(event) {
    const modal = document.getElementById('studentModal');
    if (event.target === modal) {
        closeModal();
    }
}
