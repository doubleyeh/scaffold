/**
 * 判断两数组字符串是否相同（用于按钮权限验证），数组字符串中存在相同时会自动去重（按钮权限标识不会重复）
 * @param news 新数据
 * @param old 源数据
 * @returns 两数组相同返回 `true`，反之则反
 */
export function judementSameArr(newArr: unknown[] | string[], oldArr: string[]): boolean {
	const news = removeDuplicate(newArr);
	const olds = removeDuplicate(oldArr);
	let count = 0;
	const leng = news.length;
	for (let i in olds) {
		for (let j in news) {
			if (olds[i] === news[j]) count++;
		}
	}
	return count === leng ? true : false;
}

/**
 * 判断两个对象是否相同
 * @param a 要比较的对象一
 * @param b 要比较的对象二
 * @returns 相同返回 true，反之则反
 */
export function isObjectValueEqual<T>(a: T, b: T): boolean {
	if (!a || !b) return false;
	let aProps = Object.getOwnPropertyNames(a);
	let bProps = Object.getOwnPropertyNames(b);
	if (aProps.length != bProps.length) return false;
	for (let i = 0; i < aProps.length; i++) {
		let propName = aProps[i];
		let propA = a[propName];
		let propB = b[propName];
		if (!b.hasOwnProperty(propName)) return false;
		if (propA instanceof Object) {
			if (!isObjectValueEqual(propA, propB)) return false;
		} else if (propA !== propB) {
			return false;
		}
	}
	return true;
}

/**
 * 数组、数组对象去重
 * @param arr 数组内容
 * @param attr 需要去重的键值（数组对象）
 * @returns
 */
export function removeDuplicate(arr: EmptyArrayType, attr?: string) {
	if (!Object.keys(arr).length) {
		return arr;
	} else {
		if (attr) {
			const obj: EmptyObjectType = {};
			return arr.reduce((cur: EmptyArrayType[], item: EmptyArrayType) => {
				obj[item[attr]] ? '' : (obj[item[attr]] = true && item[attr] && cur.push(item));
				return cur;
			}, []);
		} else {
			return [...new Set(arr)];
		}
	}
}

// 查找树形的完整keys
export function findTreeParent(parentId: string, list: any[], result: string[]) {
	if(list.length === 0){
		return;
	}
	// 遍历存放树的数组
	for (let item of list) {
		let value = item.value + "";
		// 遍历的数组元素存入path参数数组中
		result.push(value);
		// 如果目的节点的id值等于当前遍历元素的节点id值
		if (value == parentId) {
		// result.push(parentId);
		return;
		}

		// 当前元素的children是数组
		const children = Array.isArray(item.children) ? item.children : [];
		// 递归遍历子数组内容
		findTreeParent(parentId, children, result);
		// 利用回溯思想，当没有在当前叶树找到目的节点，依次删除存入到的path数组路径
		result.pop();
	}
}

/**
 * 列表 转 options 属性
 * @param list 
 * @param valueField value字段名,默认id
 * @param labelField label字段名,默认name
 */
export function transToOptions(list: any[], valueField: string, labelField: string){
	const valueFieldName = !valueField ? 'id' : valueField;
	const labelFieldName = !labelField ? 'name' : labelField;
	list.forEach(e=>{
		e.value = e[valueFieldName]+"";
		e.label = e[labelFieldName];
		if(e.children && e.children.length > 0){
			transToOptions(e.children, '', '');
		}
	})
}