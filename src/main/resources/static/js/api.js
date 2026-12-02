/**
 * API接口封装文件
 * 
 * 封装所有与后端交互的API请求
 * 使用fetch API进行HTTP请求
 */

// API基础路径
const API_BASE_URL = '/api/student';

/**
 * 封装fetch请求
 * 
 * @param {string} url - 请求URL
 * @param {object} options - 请求配置
 * @returns {Promise} 返回Promise对象
 */
async function request(url, options = {}) {
    try {
        // 发送请求
        const response = await fetch(url, {
            ...options,
            headers: {
                'Content-Type': 'application/json',  // 设置请求头
                ...options.headers
            }
        });
        
        // 解析响应数据
        const data = await response.json();
        
        // 返回数据
        return data;
    } catch (error) {
        // 请求失败，返回错误信息
        console.error('请求失败:', error);
        return {
            code: 500,
            message: '网络请求失败，请检查网络连接',
            data: null
        };
    }
}

/**
 * 查询所有学生
 * 
 * @returns {Promise} 返回学生列表
 */
async function getAllStudents() {
    return await request(`${API_BASE_URL}/list`);
}

/**
 * 根据ID查询学生
 * 
 * @param {number} id - 学生ID
 * @returns {Promise} 返回学生信息
 */
async function getStudentById(id) {
    return await request(`${API_BASE_URL}/${id}`);
}

/**
 * 根据条件查询学生
 * 
 * @param {object} params - 查询参数
 * @param {string} params.name - 姓名
 * @param {string} params.grade - 年级
 * @param {string} params.major - 专业
 * @returns {Promise} 返回学生列表
 */
async function searchStudents(params) {
    // 构建查询字符串
    const queryString = new URLSearchParams(params).toString();
    return await request(`${API_BASE_URL}/search?${queryString}`);
}

/**
 * 新增学生
 * 
 * @param {object} student - 学生信息
 * @returns {Promise} 返回操作结果
 */
async function addStudent(student) {
    return await request(`${API_BASE_URL}/add`, {
        method: 'POST',
        body: JSON.stringify(student)  // 将对象转为JSON字符串
    });
}

/**
 * 更新学生信息
 * 
 * @param {object} student - 学生信息
 * @returns {Promise} 返回操作结果
 */
async function updateStudent(student) {
    return await request(`${API_BASE_URL}/update`, {
        method: 'PUT',
        body: JSON.stringify(student)
    });
}

/**
 * 删除学生
 * 
 * @param {number} id - 学生ID
 * @returns {Promise} 返回操作结果
 */
async function deleteStudent(id) {
    return await request(`${API_BASE_URL}/${id}`, {
        method: 'DELETE'
    });
}

/**
 * 批量删除学生
 * 
 * @param {array} ids - 学生ID数组
 * @returns {Promise} 返回操作结果
 */
async function batchDeleteStudents(ids) {
    return await request(`${API_BASE_URL}/batch`, {
        method: 'DELETE',
        body: JSON.stringify(ids)
    });
}

/**
 * 统计学生总数
 * 
 * @returns {Promise} 返回学生总数
 */
async function getStudentCount() {
    return await request(`${API_BASE_URL}/count`);
}
